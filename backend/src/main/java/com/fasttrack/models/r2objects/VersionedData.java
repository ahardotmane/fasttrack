package com.fasttrack.models.r2objects;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
public class VersionedData<T> implements Serializable {
    private Long version;
    private T data;
}
