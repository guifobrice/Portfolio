package com.codewithbrice.portfoliobackend.Service;

import com.codewithbrice.portfoliobackend.Entity.ContactMessage;
import com.codewithbrice.portfoliobackend.Repository.ContactMessageRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Component
public class DailyEmailScheduler {

    private final ContactMessageRepository repository;
    private final EmailService emailService;

    public DailyEmailScheduler(ContactMessageRepository repository, EmailService emailService) {
        this.repository = repository;
        this.emailService = emailService;
    }

    @Scheduled(cron = "0 5 18 * * ?", zone = "America/Edmonton") // tous les jours à 13h20 heure locale Lethbridge
    public void sendDailySummary() {


        LocalDateTime todayStart = LocalDateTime.now(ZoneId.of("America/Edmonton")).toLocalDate().atStartOfDay();
        List<ContactMessage> messages = repository.findAllByCreatedAtAfter(todayStart);

        if (!messages.isEmpty()) {
            emailService.sendDailySummaryEmail(messages);
        }
    }
}