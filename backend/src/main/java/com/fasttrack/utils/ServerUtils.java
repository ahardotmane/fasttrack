package com.fasttrack.utils;

import lombok.experimental.UtilityClass;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@UtilityClass
public class ServerUtils {
    public String generateFullURL(String relativePath) {
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
        if (requestAttributes != null) {
            String protocol = requestAttributes.getRequest().getScheme();
            String serverName = requestAttributes.getRequest().getServerName();
            int serverPort = requestAttributes.getRequest().getServerPort();
            if(relativePath==null) relativePath = "";
            if(!relativePath.startsWith("/")&&!relativePath.isEmpty()) relativePath="/"+relativePath;
            if(serverPort==443||serverPort==80)
                return String.format("%s://%s", protocol, serverName)+relativePath;
            return String.format("%s://%s:%d", protocol, serverName, serverPort)+relativePath;
        } else {
            return null;
        }
    }
}
