package com.fasttrack.entities.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class PhoneNumber {
    @Column(length = 4)
    private String code;

    @Column(length = 12)
    private String phone;
}
