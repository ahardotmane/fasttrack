package com.fasttrack.models;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor(access= AccessLevel.PRIVATE)
public class WrappedUnit<T> {
    private T result;

    public static <G> WrappedUnit<G> of(G unit){
        return new WrappedUnit<>(unit);
    }
}
