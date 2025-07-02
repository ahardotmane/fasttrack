/* Mohammed Amine AYACHE (C)2022 */
package com.fasttrack.models;


import jakarta.servlet.http.HttpServletRequest;
import lombok.Builder;
import lombok.Data;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.HashSet;
import java.util.Set;

/**
 * Generic Error model implemented as a builder.
 * @author medam
 */
@Data
@Builder
public class ErrorMessage {
    public static final ErrorMessage LOGIN_DETAILS_WRONG = ErrorMessage.builder()
            .message("Account details are not correct")
            .code(404)
            .build();

    public static final ErrorMessage ACCOUNT_DISABLED = ErrorMessage.builder()
            .message("Account is disabled")
            .code(404)
            .build();

    public static final ErrorMessage AUTHENTICATION_WRONG = ErrorMessage.builder()
            .message("Either session expired or not logged in")
            .code(401)
            .build();

    private String message;
    private Set<String> subMessages;
    private String cause;
    private Integer code;
    private String self;

    public String getSelf() {
        try{
            // Catching if there is any problem because it is optional thing
            HttpServletRequest curRequest =
                    ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                            .getRequest();
            return curRequest.getServletPath();
        }
        catch (Exception e)
        {
            return null;
        }
    }

    public void addSubMessages(Throwable[] throwables) {
        if (subMessages == null) subMessages = new HashSet<>();
        for (Throwable throwable : throwables) {
            subMessages.add(throwable.getLocalizedMessage());
        }
    }
}
