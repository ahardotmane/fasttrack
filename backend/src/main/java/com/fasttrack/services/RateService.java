package com.fasttrack.services;

import com.fasttrack.models.request.RateRequest;
import com.fasttrack.models.response.RateResponse;

import java.util.List;

public interface RateService {
    RateResponse addRate(RateRequest request);
    RateResponse updateRate(Integer id,RateRequest request);
    List<RateResponse> getDisplayRates();
    List<RateResponse> getMyRates();
    List<RateResponse> getAllRates();
    void hideRate(Integer id);
}
