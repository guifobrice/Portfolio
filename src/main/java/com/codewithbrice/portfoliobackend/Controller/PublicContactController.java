package com.codewithbrice.portfoliobackend.Controller;

import com.codewithbrice.portfoliobackend.Entity.ContactMessage;
import com.codewithbrice.portfoliobackend.Mapper.ContactMapper;
import com.codewithbrice.portfoliobackend.Request.ContactRequest;
import com.codewithbrice.portfoliobackend.Service.ContactService;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/contact")
@Validated
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class PublicContactController {

    private final ContactService contactService;
    private final ContactMapper contactMapper;

    @PostMapping
    public ResponseEntity<ContactMessage> submitMessage(@Valid @RequestBody ContactRequest request,
                                                        HttpServletRequest httpRequest) throws JsonProcessingException {
        String ip = httpRequest.getRemoteAddr();
        String userAgent = httpRequest.getHeader("User-Agent");

        // Remplir IP et User-Agent côté backend
        request.setIpAddress(ip);
        request.setUserAgent(userAgent);

        // Mapper en entité
        ContactMessage entity = contactMapper.toEntity(request);

        // Enregistrer et retourner
        ContactMessage persisted = contactService.saveMessage(entity, ip, userAgent);
        return ResponseEntity.ok(persisted);
    }
}