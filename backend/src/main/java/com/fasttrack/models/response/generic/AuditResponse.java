package com.fasttrack.models.response.generic;

import com.fasttrack.models.response.UserResponse;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
public class AuditResponse implements Serializable {
    private UserResponse updatedBy;
    private UserResponse createdBy;
    private Date createdAt;
    private Date updatedAt;

}
