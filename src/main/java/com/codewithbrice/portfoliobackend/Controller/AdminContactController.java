package com.codewithbrice.portfoliobackend.Controller;

import com.codewithbrice.portfoliobackend.Entity.ContactMessage;
import com.codewithbrice.portfoliobackend.Repository.ContactMessageRepository;
import com.codewithbrice.portfoliobackend.Response.PageResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/admin/messages")
@SecurityRequirement(name = "basicAuth")
public class AdminContactController {

    private final ContactMessageRepository repository;

    public AdminContactController(ContactMessageRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public PageResponse<ContactMessage> listMessages(
            @ParameterObject
            @PageableDefault(sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        Page<ContactMessage> page = repository.findAllByOrderByCreatedAtDesc(pageable);
        return new PageResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }

    @PutMapping("/{id}/read")
    public ContactMessage markRead(@PathVariable UUID id) {
        ContactMessage message = repository.findById(id).orElseThrow();
        message.markAsRead();
        return repository.save(message);
    }

    @DeleteMapping("/{id}")
    public void deleteMessage(@PathVariable UUID id) {
        repository.deleteById(id);
    }
}