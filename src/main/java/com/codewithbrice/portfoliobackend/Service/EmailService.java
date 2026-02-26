package com.codewithbrice.portfoliobackend.Service;

import com.codewithbrice.portfoliobackend.Entity.ContactMessage;
import com.codewithbrice.portfoliobackend.Request.ContactRequest;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void sendEmailAsync(ContactRequest message) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "UTF-8");
            helper.setFrom("briceguifo2017@outlook.com");
            helper.setTo("briceguifo2013@gmail.com"); // ton email de réception
            helper.setSubject("Nouveau message de " + message.getEmail());


            if (message.getMessage() == null || message.getMessage().isBlank())
                message.setMessage("Aucun message à envoyer aujourd'hui.");

            helper.setText(message.getMessage(), false);
            mailSender.send(mimeMessage);
            System.out.println("Email envoyé pour : " + message.getEmail());
        } catch (Exception e) {
            throw new RuntimeException("Echec envoi email", e);
        }
    }

    @Async
    public void sendDailySummaryEmail(List<ContactMessage> messages) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "UTF-8");
            helper.setFrom("briceguifo2017@outlook.com");
            helper.setTo("briceguifo2013@gmail.com"); // ton email de réception
            helper.setSubject("Résumé des messages de la journée");

            StringBuilder body = new StringBuilder();
            for (ContactMessage msg : messages) {
                body.append("De: ").append(msg.getEmail())
                        .append("\nMessage: ").append(msg.getMessage())
                        .append("\n---\n");
            }
            helper.setText(body.toString(), false);
            mailSender.send(mimeMessage);
            System.out.println("Email récapitulatif quotidien envoyé !");
        } catch (Exception e) {
            throw new RuntimeException("Echec envoi email récapitulatif", e);
        }
    }
}