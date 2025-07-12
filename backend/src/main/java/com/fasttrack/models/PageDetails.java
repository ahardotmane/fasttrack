package com.fasttrack.models;


import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class PageDetails implements Serializable {

    private int numberOfElements;

    private int size;

    private long totalElements;

    private int totalPages;

    private int number;

    public PageDetails(int numberOfElements, int size, long totalElements, int totalPages, int number) {
        this.numberOfElements=numberOfElements;
        this.size=size;
        this.totalElements=totalElements;
        this.totalPages=totalPages;
        this.number=number;
    }

    public static <T> PageDetails fromPage(Page<T> page) {
        return new PageDetails(
                page.getNumberOfElements(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.getNumber());
    }
}
