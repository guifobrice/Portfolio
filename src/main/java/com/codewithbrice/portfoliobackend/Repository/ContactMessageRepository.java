package com.codewithbrice.portfoliobackend.Repository;

import com.codewithbrice.portfoliobackend.Entity.ContactMessage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface ContactMessageRepository extends JpaRepository<ContactMessage, UUID> {

    // Nombre de messages envoyés depuis une IP après un certain instant
    long countByIpAddressAndCreatedAtAfter(String ipAddress, LocalDateTime after);

    // Pagination par date décroissante
    Page<ContactMessage> findAllByOrderByCreatedAtDesc(Pageable pageable);

    // ✅ Tous les messages créés après un instant donné (pour le scheduler)
    List<ContactMessage> findAllByCreatedAtAfter(LocalDateTime after);
}