package com.fasttrack.services;

import com.fasttrack.models.request.MarketingRequest;

public interface MarketingService {
    void sendMarketingMail(MarketingRequest request);
    Long getMailingListNumber();
}
