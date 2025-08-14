package com.fasttrack.utils.services;

import com.fasttrack.config.EmailConfig;
import com.fasttrack.exceptions.ValidationException;
import com.fasttrack.utils.StringUtils;
import jakarta.mail.Address;
import jakarta.mail.Message;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmailService {
    private final EmailConfig emailConfig;

    public boolean sendEmailBCC(List<String> emails, String body, String subject,String replyTo) {
        try {
            Session session = emailConfig.buildSession();
            MimeMessage message = new MimeMessage(session);
            emailConfig.setFrom(message);
            message.setSubject(subject);
            MimeMultipart multipart = new MimeMultipart("related");
            MimeBodyPart htmlPart = new MimeBodyPart();
            htmlPart.setContent(body, "text/html");
            multipart.addBodyPart(htmlPart);
            for (String email : emails) {
                message.addRecipient(Message.RecipientType.BCC, new InternetAddress(email));
            }
            if (!StringUtils.isEmpty(replyTo)) {
                message.setReplyTo(new Address[]{ new InternetAddress(replyTo) });
            }
            message.setContent(multipart);
            Transport.send(message);
            return true;
        } catch (Exception e) {
            throw new ValidationException("email.not.sent",e);
        }
    }

    public boolean sendEmailBCC(List<String> emails, String body, String subject) {
        return sendEmailBCC(emails,body,subject,null);
    }

    public boolean sendEmailBCC(String email, String body, String subject) {
        return sendEmailBCC(Collections.singletonList(email),body,subject);
    }

    @Async
    public void sendEmailBCCAsync(String email, String body, String subject) {
        sendEmailBCC(Collections.singletonList(email),body,subject);
    }

    @Async
    public void sendEmailBCCAsync(List<String> emails, String body, String subject) {
        sendEmailBCC(emails,body,subject,null);
    }

    @Async
    public void sendEmailBCCAsync(List<String> emails, String body, String subject,String replyTo){
        sendEmailBCC(emails,body,subject,replyTo);
    }
}
