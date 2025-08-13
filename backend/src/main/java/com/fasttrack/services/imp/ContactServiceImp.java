package com.fasttrack.services.imp;

import com.fasttrack.exceptions.ValidationException;
import com.fasttrack.models.request.ContactRequest;
import com.fasttrack.models.request.MarketingRequest;
import com.fasttrack.services.ContactService;
import com.fasttrack.utils.services.EmailService;
import com.fasttrack.utils.services.LocaleService;
import com.fasttrack.utils.views.TemplateEngine;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ContactServiceImp implements ContactService {
    private final EmailService emailService;
    private final TemplateEngine templateEngine;
    private final LocaleService localeService;
    @Value("${contact.support.email}")
    private String supportEmail;

    @Override
    public void receiveContact(ContactRequest request) {
        emailService.sendEmailBCC(
                Arrays.asList(supportEmail,request.getEmail()),
                getBody(request),
                String.format(localeService.getMessage("contactus.title"),request.getTitle()),
                request.getEmail()
        );
    }

    private String getBody(ContactRequest request) {
        Map<String, Object> params = new HashMap<>();
        params.put("contactRequest", request);
        params.put("labelReceiptTitle", localeService.getMessage("contactus.label.receipt.title"));
        params.put("labelHello", localeService.getMessage("contactus.label.hello"));
        params.put("labelThankYou", localeService.getMessage("contactus.label.thank.you"));
        params.put("labelFirstName", localeService.getMessage("contactus.label.first.name"));
        params.put("labelLastName", localeService.getMessage("contactus.label.last.name"));
        params.put("labelEmail", localeService.getMessage("contactus.label.email"));
        params.put("labelQuestion", localeService.getMessage("contactus.label.question"));
        params.put("labelFooterNote", localeService.getMessage("contactus.label.footer.note"));
        try {
            return templateEngine.renderFile("contactus.html", params);
        } catch (IOException e) {
            throw new ValidationException("template.not.rendered", e);
        }
    }
}
