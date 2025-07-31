package com.fasttrack.models;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LabelValue<T> {
    private String label;
    private T value;
}
