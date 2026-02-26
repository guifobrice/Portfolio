package com.codewithbrice.portfoliobackend.Consumer;

import com.codewithbrice.portfoliobackend.Request.ContactRequest;
import com.codewithbrice.portfoliobackend.Service.EmailService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EmailConsumer {

    private final EmailService emailService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public EmailConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(topics = "contact.message.created", groupId = "email-group")
    public void consume(String messageJson) {
        try {
            ContactRequest message = objectMapper.readValue(messageJson, ContactRequest.class);
            emailService.sendEmailAsync(message); // envoi asynchrone
            System.out.println("Consumer - Email: " + message.getEmail());
            System.out.println("Consumer - Message: " + message.getMessage());
        } catch (Exception e) {
            System.err.println("Erreur lors de l'envoi de l'email: " + e.getMessage());
            // Fallback : le message reste en DB
        }
    }
}