package com.fasttrack.services.imp;

import com.fasttrack.models.BaseUploadModel;
import com.fasttrack.models.http.ConversionResponse;
import com.fasttrack.parameters.R2Params;
import com.fasttrack.services.CurrencyService;
import com.fasttrack.utils.JSONConverter;
import com.fasttrack.utils.http.APIResponse;
import com.fasttrack.utils.http.HttpClient;
import com.fasttrack.utils.http.HttpClientBuilder;
import com.fasttrack.utils.services.CloudflareR2Service;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CurrencyServiceImp implements CurrencyService {
    private final CloudflareR2Service r2Service;
    private final R2Params r2Params;
    private static HttpClient httpClient;
    private static final String base = "MAD";
    private static final List<String> availableCurrencies = Arrays.asList("EUR","GBP","USD");

    @Value("${currency.exchange.endpoint}")
    private String url;
    @Value("${currency.exchange.api_key}")
    private String key;

    @PostConstruct
    public void initDependencies(){
        httpClient = HttpClientBuilder
                .builder()
                .url(url)
                .anonymous()
                .build();
    }

    @Override
    public void updateData() throws Exception {
        if(httpClient==null)
            return;
        APIResponse<ConversionResponse> response = httpClient.GET(String.format("/v6/%s/latest/%s",key,base), ConversionResponse.class);
        if(response.isSuccess()&& response.isConvertable()){
            ConversionResponse body = response.getBody();
            if("success".equals(body.getResult())){
                Map<String,Float> rates = new HashMap<>();
                for(String currency : availableCurrencies){
                    if(body.getRates().containsKey(currency))
                        rates.put(currency,body.getRates().get(currency));
                }
                String dataAsJson = JSONConverter.stringify(rates);
                byte[] data = dataAsJson.getBytes();
                BaseUploadModel request = BaseUploadModel.builder()
                        .contentType("application/json")
                        .contentLength(data.length)
                        .name(r2Params.getCurrencyFilename())
                        .path("")
                        .flow(new ByteArrayInputStream(data))
                        .build();
                r2Service.uploadFile(request,r2Params.getBucketName());
            }
        }
    }
}
