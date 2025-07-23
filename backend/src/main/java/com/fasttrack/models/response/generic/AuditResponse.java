package com.fasttrack.models.response.generic;

import com.fasttrack.models.response.UnitUserResponse;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
public class AuditResponse implements Serializable {
    private UnitUserResponse updatedBy;
    private UnitUserResponse createdBy;
    private Date createdAt;
    private Date updatedAt;

}
