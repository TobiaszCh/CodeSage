package com.educator.controller;

import com.educator.core.contact.ContactMessageService;
import com.educator.core.contact.dto.ContactMessageDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequiredArgsConstructor
@RequestMapping("/contact")
public class ContactController {
    private final ContactMessageService contactMessageService;
    @PostMapping
    public void submit(@Valid @RequestBody ContactMessageDto dto) {
        contactMessageService.submit(dto);
    }
}
