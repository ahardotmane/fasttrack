package com.fasttrack.models.response;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class UserDetailsResponse implements Serializable {
    private String username;
    private List<String> privileges;
}
