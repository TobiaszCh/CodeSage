package com.educator.core.contact;

import com.educator.core.contact.dto.ContactMessageDto;
import org.springframework.stereotype.Component;

@Component
public class ContactMessageMapper {

    public ContactMessage mapToContactMessage(ContactMessageDto dto) {
        return new ContactMessage(
                dto.getFirstName().strip(),
                dto.getLastName().strip(),
                dto.getEmail(),
                dto.getSubject().strip(),
                dto.getTopic().strip());
    }

}
