package com.fasttrack.utils.services;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LocaleService {
    private static LocaleService instance;
    private final MessageSource messageSource;

    public String getMessage(String property) {
        try{
            return messageSource.getMessage(property,null,LocaleContextHolder.getLocale());
        }catch (Throwable e){
            return property;
        }
    }

    @PostConstruct
    void init(){
        instance = this;
    }

    public static LocaleService getInstance() {
        if(instance==null)
            throw new NullPointerException("Cannot get LocaleService instance");
        return instance;
    }
}
