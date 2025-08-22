package com.fasttrack.services.imp;

import com.fasttrack.models.LabelValue;
import com.fasttrack.models.jpadto.MapWrapper;
import com.fasttrack.models.r2objects.PlanDescription;
import com.fasttrack.models.response.DashboardStatisticResponse;
import com.fasttrack.models.response.PlanResponse;
import com.fasttrack.repositories.BookingRepository;
import com.fasttrack.repositories.TicketRepository;
import com.fasttrack.repositories.UserRepository;
import com.fasttrack.services.StatisticService;
import com.fasttrack.utils.enumeration.BookingStatus;
import com.fasttrack.utils.enumeration.TicketStatus;
import com.fasttrack.utils.services.LocaleService;
import com.fasttrack.utils.services.PlansDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Month;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StatisticServiceImp implements StatisticService {
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;
    private final LocaleService localeService;
    private final PlansDetailsService plansDetailsService;


    @Override
    public DashboardStatisticResponse getDashboardStatistics() {
        DashboardStatisticResponse out = new DashboardStatisticResponse();
        out.setPlans(formatPlan(bookingRepository.countByPlan()));
        out.setStatuses(formatStatusBooking(bookingRepository.countByStatus()));
        out.setYear(formatYearBooking(bookingRepository.countByMonthInCurrentYear()));
        out.setUsers(formatUserData(userRepository.countByStatus()));
        out.setTickets(formatStatusTicket(ticketRepository.countByStatus()));
        return out;
    }

    /******** private Utils **************/
    private Map<String, LabelValue<Long>> formatStatusBooking(List<MapWrapper<BookingStatus,Long>> data){
        Map<String, LabelValue<Long>> out = new HashMap<>();
        Map<BookingStatus,Long> map = MapWrapper.toMap(data);
        for(BookingStatus status : BookingStatus.values()){
            Long value = 0l;
            if(map.containsKey(status)){
                value = map.get(status);
            }
            out.put(status.name(),new LabelValue<>(localeService.getMessage(status.getLabel()),value));
        }
        return out;
    }

    private Map<Month,Long> formatYearBooking(List<MapWrapper<Integer,Long>> data){
        Map<Month, Long> out = new HashMap<>();
        Map<Integer,Long> map = MapWrapper.toMap(data);
        for(Month month : Month.values()){
            Long value = 0l;
            if(map.containsKey(month.getValue())){
                value = map.get(month.getValue());
            }
            out.put(month,value);
        }
        return out;
    }

    private Map<String,Long> formatUserData(List<MapWrapper<Boolean,Long>> data){
        Map<Boolean,Long> map = MapWrapper.toMap(data);
        Map<String, Long> out = new HashMap<>();
        Long active = 0L;
        Long inactive = 0L;

        if (map.containsKey(true)) {
            active = map.get(true);
        }
        if (map.containsKey(false)) {
            inactive = map.get(false);
        }

        out.put(localeService.getMessage("ACTIVE"), active);
        out.put(localeService.getMessage("INACTIVE"), inactive);
        return out;
    }

    private Map<String,Long> formatPlan(List<MapWrapper<String,Long>> data){
        Map<String, PlanDescription> plans = plansDetailsService.getPlansDetails();
        Map<String, Long> out = new HashMap<>();
        Map<String,Long> fetched = MapWrapper.toMap(data);
        if(plans==null)
            return fetched;
        for(Map.Entry<String,PlanDescription> entry : plans.entrySet()){
            Long value = 0l;
            if(fetched.containsKey(entry.getKey()))
                value = fetched.get(entry.getKey());
            out.put(entry.getValue().getTitle(),value);
        }
        return out;
    }

    private Map<String, LabelValue<Long>> formatStatusTicket(List<MapWrapper<TicketStatus,Long>> data){
        Map<String, LabelValue<Long>> out = new HashMap<>();
        Map<TicketStatus,Long> map = MapWrapper.toMap(data);
        for(TicketStatus status : TicketStatus.values()){
            Long value = 0l;
            if(map.containsKey(status)){
                value = map.get(status);
            }
            out.put(status.name(),new LabelValue<>(localeService.getMessage(status.getLabel()),value));
        }
        return out;
    }
}
