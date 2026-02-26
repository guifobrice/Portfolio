package com.codewithbrice.portfoliobackend.Mapper;

import com.codewithbrice.portfoliobackend.Entity.ContactMessage;
import com.codewithbrice.portfoliobackend.Request.ContactRequest;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
public class ContactMapper {

    public ContactMessage toEntity(ContactRequest request) {
        if (request == null) {
            return null;
        }

        ContactMessage message = new ContactMessage();
        message.setName(request.getName());
        message.setEmail(request.getEmail());
        message.setMessage(request.getMessage());
        message.setIpAddress(request.getIpAddress());
        message.setUserAgent(request.getUserAgent());

        return message;
    }

    public ContactRequest toRequest(ContactMessage entity) {
        if (entity == null) {
            return null;
        }

        ContactRequest request = new ContactRequest();
        request.setName(entity.getName());
        request.setEmail(entity.getEmail());
        request.setMessage(entity.getMessage());
        request.setIpAddress(entity.getIpAddress());
        request.setUserAgent(entity.getUserAgent());

        return request;
    }
}