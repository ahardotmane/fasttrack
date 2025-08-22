package com.fasttrack.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class JWTAuthenticationSuccess {
    private String header;
    private String prefix;
    private String token;
    private String email;
    private Date expiredAt;
}
