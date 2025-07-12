package com.fasttrack.services.imp;

import com.fasttrack.entities.auth.User;
import com.fasttrack.entities.booking.Booking;
import com.fasttrack.entities.booking.Rate;
import com.fasttrack.exceptions.EntityNotFoundException;
import com.fasttrack.exceptions.ValidationException;
import com.fasttrack.mappers.RateMapper;
import com.fasttrack.models.request.RateRequest;
import com.fasttrack.models.response.RateResponse;
import com.fasttrack.repositories.BookingRepository;
import com.fasttrack.repositories.RateRepository;
import com.fasttrack.services.LoggedUserService;
import com.fasttrack.services.RateService;
import com.fasttrack.utils.services.LocaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RateServiceImp implements RateService {
    private final RateRepository rateRepository;
    private final BookingRepository bookingRepository;
    private final LoggedUserService loggedUserService;
    private final RateMapper rateMapper;

    @Override
    @Transactional
    public RateResponse addRate(RateRequest request) {
        if (request.getBookingId() == null) {
            throw new ValidationException("booking.id.required");
        }
        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() -> new EntityNotFoundException("booking.not.found"));
        User currentUser = loggedUserService.getCurrentUser();
        if (!booking.getCreator().getId().equals(currentUser.getId())) {
            throw new ValidationException("rate.not.allowed");
        }
        Rate rate = rateMapper.fromRequest(request);
        return rateMapper.toResponse(rateRepository.save(rate));
    }

    @Override
    @Transactional
    public RateResponse updateRate(Integer id, RateRequest request) {
        Rate rate = getOne(id);
        User currentUser = loggedUserService.getCurrentUser();
        if (!rate.getCreatedBy().getId().equals(currentUser.getId())) {
            throw new ValidationException("rate.update.not.allowed");
        }
        rate = rateMapper.partialUpdate(request,rate);
        return rateMapper.toResponse(rateRepository.save(rate));
    }

    @Override
    public List<RateResponse> getDisplayRates() {
        return rateRepository.findAllActive()
                .stream()
                .map(rateMapper::toResponse)
                .toList();
    }

    @Override
    public List<RateResponse> getMyRates() {
        return rateRepository.findAllByCreator(loggedUserService.getCurrentUser())
                .stream()
                .map(rateMapper::toResponse)
                .toList();
    }

    @Override
    public List<RateResponse> getAllRates() {
        return rateRepository.findAll()
                .stream()
                .map(rateMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public void hideRate(Integer id) {
        Rate rate = getOne(id);
        rate.setHidden(true);
        rateRepository.save(rate);
    }


    /******** private Utils **************/
    private Rate getOne(Integer id){
        return rateRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("rate.not.found"));
    }
}
