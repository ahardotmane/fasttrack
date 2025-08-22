package com.fasttrack.crons;

import com.fasttrack.services.CurrencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CurrencyCron {
    private final CurrencyService currencyService;

    @Scheduled(cron = "0 0 0 * * *")
    public void run() {
        try {
            currencyService.updateData();
        }catch (Throwable e){
            e.printStackTrace();
        }
    }
}
