package com.codewithbrice.portfoliobackend.Service;

import com.codewithbrice.portfoliobackend.Entity.ContactMessage;
import com.codewithbrice.portfoliobackend.Mapper.ContactMapper;
import com.codewithbrice.portfoliobackend.Producer.ContactKafkaProducer;
import com.codewithbrice.portfoliobackend.Repository.ContactMessageRepository;
import com.codewithbrice.portfoliobackend.Request.ContactRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import org.jsoup.safety.Safelist;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.jsoup.Jsoup;

import java.time.Instant;
import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class ContactService {
    private final ContactMessageRepository repository;
    private final ContactKafkaProducer kafkaProducer;
    private final ContactMapper contactMapper;

    @Transactional
    public ContactMessage saveMessage(ContactMessage message, String ipAddress, String userAgent) throws JsonProcessingException {

        // Anti-spam : max 5 messages / IP / heure
        LocalDateTime oneHourAgo = LocalDateTime.now().minusSeconds(3600);
        long count = repository.countByIpAddressAndCreatedAtAfter(ipAddress, oneHourAgo);
        if (count >= 5) {
            throw new RuntimeException("Too many messages from this IP");
        }

        // Nettoyer HTML
        message.setMessage(Jsoup.clean(message.getMessage(), Safelist.none()));
        message.setIpAddress(ipAddress);
        message.setUserAgent(userAgent);

        ContactMessage saved = repository.save(message);

        // Publier sur Kafka
        String payload = String.format("{\"id\":\"%s\",\"email\":\"%s\",\"message\":\"%s\",\"createdAt\":\"%s\"}",
                saved.getId(),
                saved.getEmail(),
                saved.getMessage().replace("\"", "\\\""), // échappe les guillemets
                saved.getCreatedAt());
        kafkaProducer.sendMessage(payload);

        return saved;
    }
}