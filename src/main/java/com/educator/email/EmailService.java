package com.educator.email;

import com.educator.core.contact.ContactMessage;
import com.educator.core.exception.CodeSageRuntimeException;
import lombok.RequiredArgsConstructor;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.io.File;
import java.io.IOException;


@Service
@RequiredArgsConstructor
public class EmailService {

    private final static String REGISTRATION_WELCOME = "src/main/resources/registration-welcome.html";
    private final JavaMailSender javaMailSender;
    @Value("${app.email.from}")
    private String senderEmailAddress;

    public void sendWelcomeMessage(String to) throws MessagingException {
        if (to == null) {
            throw new CodeSageRuntimeException("String to is null");
        }
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage);
        helper.setFrom(senderEmailAddress);
        helper.setTo(to);
        helper.setSubject("Powitanie");
        helper.setText(convertHtmlToString(), true);
        javaMailSender.send(mimeMessage);
    }

    public void sendContactMessage(ContactMessage message) throws MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage);
        helper.setFrom(senderEmailAddress);
        helper.setTo(senderEmailAddress);
        helper.setSubject(message.getSubject());
        helper.setReplyTo(message.getEmail());
        helper.setText(formatContactMessageBody(message));
        javaMailSender.send(mimeMessage);
    }

    private String formatContactMessageBody(ContactMessage message) {
        return "CODE SAGE | Formularz kontaktowy\n" +
                "--------------------------------------------------\n\n" +
                "Nadawca: " + message.getFirstName() + " " + message.getLastName() + "\n" +
                "E-mail: " + message.getEmail() + "\n" +
                "Temat: " + message.getSubject() + "\n\n" +
                "Treść wiadomości:\n\n" +
                message.getTopic() + "\n\n" +
                "--------------------------------------------------\n" +
                "Wiadomość wysłana za pośrednictwem codesage.pl";
    }

    private String convertHtmlToString() {
        File file = new File(REGISTRATION_WELCOME);
        try {
            Document document = Jsoup.parse(file);
            return document.html();
        } catch (IOException ex) {
            throw new CodeSageRuntimeException("Path is failed: " + ex.getMessage());
        }
    }

}
