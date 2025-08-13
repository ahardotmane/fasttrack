package com.fasttrack.parameters;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Getter
public class R2Params {
    @Value("${settings.bucket}")
    private String bucketName;
    @Value("${bucket.settings.filename}")
    private String settingsFilename;
    @Value("${bucket.currency.filename}")
    private String currencyFilename;
    @Value("${bucket.plans.filename}")
    private String plansFilename;
    @Value("${bucket.blog.folder}")
    private String blogFolder;
    @Value("${bucket.assets.folder}")
    private String assetsFolder;
    @Value("${bucket.ticket.folder}")
    private String ticketFolder;
}
