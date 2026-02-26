package com.codewithbrice.portfoliobackend.Entity;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "pf_contact_messages", indexes = {
        @Index(name = "idx_contact_created_at", columnList = "createdAt"),
        @Index(name = "idx_contact_ip", columnList = "ipAddress"),
        @Index(name = "idx_contact_is_read", columnList = "isRead")
})
public class ContactMessage {

    @Id
    @GeneratedValue
    private UUID id;

    @NotBlank
    @Size(min = 2, max = 100)
    private String name;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(max = 1000)
    @Column(length = 1000)
    private String message;

    private String ipAddress;

    private String userAgent;

    private boolean isRead = false;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt = LocalDateTime.now();

    public void markAsRead() {
        this.isRead = true;
    }

}
