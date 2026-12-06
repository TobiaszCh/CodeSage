package com.educator.core.contact;

import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
public class ContactMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "contact_message_seq_generator")
    @SequenceGenerator(name = "contact_message_seq_generator", sequenceName = "contact_message_seq", allocationSize = 1)
    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String subject;

    private String topic;

    private LocalDateTime createdAt;

    public ContactMessage(String firstName, String lastName, String email, String subject, String topic) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.subject = subject;
        this.topic = topic;
        this.createdAt = LocalDateTime.now();
    }

}
