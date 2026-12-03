package com.educator.core.contact;

import com.educator.core.contact.dto.ContactMessageDto;
import com.educator.core.outbox_event.OutboxEventService;
import com.educator.core.outbox_event.OutboxEventType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ContactMessageService {

    private final ContactMessageRepository contactMessageRepository;
    private final ContactMessageMapper contactMessageMapper;
    private final OutboxEventService outboxEventService;

    @Transactional
    public void submit(ContactMessageDto dto) {
        ContactMessage message = contactMessageRepository.save(contactMessageMapper.mapToContactMessage(dto));
        outboxEventService.createOutboxEvent(message.getId().toString(), OutboxEventType.CONTACT_EMAIL);
    }
}
