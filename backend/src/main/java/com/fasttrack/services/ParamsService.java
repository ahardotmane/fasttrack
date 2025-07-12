package com.fasttrack.services;

import com.fasttrack.models.response.EnumerationResponse;
import com.fasttrack.models.response.TicketCategoryResponse;

import java.util.List;

public interface ParamsService {
    List<EnumerationResponse> getTicketStatus();
    List<TicketCategoryResponse> getTicketCategories();
}
