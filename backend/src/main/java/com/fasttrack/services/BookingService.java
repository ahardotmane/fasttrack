package com.fasttrack.services;

import com.fasttrack.models.request.BookingRequest;
import com.fasttrack.models.response.BookingResponse;
import com.fasttrack.models.response.PlanResponse;

import java.util.List;

public interface BookingService {
    BookingResponse book(BookingRequest request);
    List<PlanResponse> getAllPlans();
}
