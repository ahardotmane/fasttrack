package com.fasttrack.services.imp;

import com.fasttrack.models.response.EnumerationResponse;
import com.fasttrack.models.response.TicketCategoryResponse;
import com.fasttrack.services.ParamsService;
import com.fasttrack.utils.enumeration.TicketStatus;
import com.fasttrack.utils.enumeration.TicketType;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ParamsServiceImp implements ParamsService {
    @Override
    public List<EnumerationResponse> getTicketStatus() {
        List<EnumerationResponse> out = new ArrayList<>();
        for(TicketStatus value : TicketStatus.values()){
            out.add(
                    EnumerationResponse.builder()
                            .name(value.name())
                            .label(value.getLabel())
                            .build()
            );
        }
        return out;
    }

    @Override
    public List<TicketCategoryResponse> getTicketCategories() {
        List<TicketCategoryResponse> out = new ArrayList<>();
        for(TicketType value : TicketType.values()){
            out.add(
                    TicketCategoryResponse.builder()
                            .bookingRequired(value.isBookingRequired())
                            .name(value.name())
                            .label(value.getLabel())
                            .build()
            );
        }
        return out;
    }
}
