package com.educator.core.contact.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Getter
@Setter
public class ContactMessageDto {

    @NotBlank(message = "Imię jest wymagane")
    @Size(max = 100, message = "Imię może mieć maksymalnie {max} znaków")
    private String firstName;

    @NotBlank(message = "Nazwisko jest wymagane")
    @Size(max = 100, message = "Nazwisko może mieć maksymalnie {max} znaków")
    private String lastName;

    @NotBlank(message = "Adres e-mail jest wymagany")
    @Email(message = "Podaj poprawny adres e-mail")
    @Size(max = 254, message = "Adres e-mail może mieć maksymalnie {max} znaków")
    private String email;

    @NotBlank(message = "Temat jest wymagany")
    @Size(max = 200, message = "Temat może mieć maksymalnie {max} znaków")
    private String subject;

    @NotBlank(message = "Treść wiadomości jest wymagana")
    @Size(max = 5000, message = "Treść wiadomości może mieć maksymalnie {max} znaków")
    private String topic;

}
