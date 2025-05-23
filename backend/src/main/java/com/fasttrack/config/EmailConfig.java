package com.fasttrack.config;

import jakarta.mail.Authenticator;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.io.UnsupportedEncodingException;
import java.util.Properties;

@Configuration
@Getter
public class EmailConfig {
    @Value("${mail.host}")
    private String host;

    @Value("${mail.port}")
    private int port;

    @Value("${mail.ssl.enabled}")
    private boolean sslEnabled;

    @Value("${mail.auth.email}")
    private String authEmail;

    @Value("${mail.auth.password}")
    private String authPassword;

    @Value("${mail.from.email}")
    private String fromEmail;

    @Value("${mail.from.name}")
    private String fromName;

    public Session buildSession(){
        Properties properties = new Properties();
        properties.put("mail.smtp.auth", true);
        properties.put("mail.smtp.starttls.enable", sslEnabled);
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", port);

        return Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(authEmail, authPassword);
            }
        });
    }

    public void setFrom(MimeMessage message) throws UnsupportedEncodingException, MessagingException {
        message.setFrom(new InternetAddress(fromEmail,fromName));
    }
}
