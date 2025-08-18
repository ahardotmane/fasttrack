package com.fasttrack.services.imp;

import com.fasttrack.entities.booking.MailingList;
import com.fasttrack.exceptions.EntityNotFoundException;
import com.fasttrack.exceptions.GenericApplicationException;
import com.fasttrack.exceptions.ValidationException;
import com.fasttrack.models.request.MarketingRequest;
import com.fasttrack.repositories.MailingListRepository;
import com.fasttrack.services.MarketingService;
import com.fasttrack.utils.CollectionsUtil;
import com.fasttrack.utils.services.EmailService;
import com.fasttrack.utils.views.TemplateEngine;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
@RequiredArgsConstructor
public class MarketingServiceImp implements MarketingService {
    private final EmailService emailService;
    private final TemplateEngine templateEngine;
    private final MailingListRepository mailingListRepository;

    @Override
    public void sendMarketingMail(MarketingRequest request) {
        Set<String> emails = getList();
        if(CollectionsUtil.isEmpty(emails))
            throw new EntityNotFoundException("marketing.list.empty");
        Integer batchSize = request.getBatchUnit();
        List<List<String>> batches = new ArrayList<>(
                IntStream.range(0, (emails.size() + batchSize - 1) / batchSize)
                        .mapToObj(i -> emails.stream()
                                .skip((long) i * batchSize)
                                .limit(batchSize)
                                .collect(Collectors.toList()))
                        .toList()
        );
        for(List<String> batch : batches){
            emailService.sendEmailBCC(
                    batch,
                    getBody(request),
                    request.getTitle()
            );
            try {
                Thread.sleep(request.getTimeout());
            } catch (InterruptedException e) {
                throw new GenericApplicationException(e);
            }
        }
    }

    @Override
    public Long getMailingListNumber() {
        return mailingListRepository.count();
    }

    /********** private Utils ************/
    private Set<String> getList(){
        return mailingListRepository.findAll()
                .stream().map(MailingList::getEmail).collect(Collectors.toSet());
    }

    private String getBody(MarketingRequest request){
        Map<String,Object> params = new HashMap<>();
        params.put("content",request.getMessage());
        try {
            return templateEngine.renderFile("marketing.html",params);
        } catch (IOException e) {
            throw new ValidationException("template.not.rendered",e);
        }
    }
}
