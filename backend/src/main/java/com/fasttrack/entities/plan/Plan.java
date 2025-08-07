package com.fasttrack.entities.plan;

import com.fasttrack.utils.converters.StringListColonConverter;
import com.fasttrack.utils.converters.StringListConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Table(name = "plan")
@Entity
@Getter
@Setter
public class Plan {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String code;

    private Float priceAdult;

    private Float priceMinor;

    private Float priceBaby;

    @Convert(converter = StringListConverter.class)
    private List<String> airports;

    @Column(name="active",columnDefinition = "TINYINT(1) default 1")
    private Boolean active;
}
