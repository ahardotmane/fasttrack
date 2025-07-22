package com.fasttrack.mappers;

import com.fasttrack.entities.booking.Rate;
import com.fasttrack.models.request.RateRequest;
import com.fasttrack.models.response.RateResponse;
import org.mapstruct.*;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface RateMapper {
    RateResponse toResponse(Rate rate);
    Rate fromRequest(RateRequest request);
    Rate partialUpdate(RateRequest request, @MappingTarget Rate rate);
}
