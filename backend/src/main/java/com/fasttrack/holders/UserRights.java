package com.fasttrack.holders;

import com.fasttrack.services.LoggedUserService;
import com.fasttrack.services.RightsService;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Scope(value = "session", proxyMode = ScopedProxyMode.TARGET_CLASS)
@RequiredArgsConstructor
@Getter
public class UserRights {
    private final RightsService rightsService;
    private final LoggedUserService loggedUserService;

    @PostConstruct
    public void init(){
        privileges = rightsService.getCurrentRights();
        username = loggedUserService.getUsername();
    }

    private List<String> privileges;

    private String username;
}
