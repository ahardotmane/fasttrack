package com.fasttrack.mappers;

import com.fasttrack.entities.booking.Booking;
import com.fasttrack.entities.booking.Passenger;
import com.fasttrack.entities.booking.PrimaryPassenger;
import com.fasttrack.entities.plan.Plan;
import com.fasttrack.models.request.*;
import com.fasttrack.models.response.*;
import com.fasttrack.utils.enumeration.BookingStatus;
import com.fasttrack.utils.services.LocaleService;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING
)
public abstract class BookingMapper {
    @Autowired
    private LocaleService localService;

    // Booking
    @Mapping(source = "status", target = "statusLabel",qualifiedByName = "adaptStatus")
    public abstract BookingResponse toResponse(Booking booking);
    @Mapping(source = "status", target = "statusLabel",qualifiedByName = "adaptStatus")
    public abstract UnitBookingResponse toUnitResponse(Booking booking);
    public abstract Booking fromRequest(BookingRequest request);
    public abstract Booking partialUpdate(BookingRequest request, @MappingTarget Booking booking);
    public abstract Booking partialUpdate(UpdateBookingRequest request, @MappingTarget Booking booking);

    // Passenger
    public abstract PassengerResponse toResponse(Passenger passenger);
    public abstract Passenger fromRequest(PassengerRequest request);
    public abstract Passenger partialUpdate(PassengerRequest request, @MappingTarget Passenger passenger);

    // PrimaryPassenger
    public abstract PrimaryPassengerResponse toResponse(PrimaryPassenger primaryPassenger);
    public abstract PrimaryPassenger fromRequest(PrimaryPassengerRequest request);
    public abstract PrimaryPassenger partialUpdate(PrimaryPassengerRequest request, @MappingTarget PrimaryPassenger primaryPassenger);

    //Plans
    public abstract PlanResponse toResponse(Plan plan);

    @Named("adaptStatus")
    protected String adaptStatus(BookingStatus status){
        if(status==null) return null;
        return localService.getMessage(status.getLabel());
    }
}
