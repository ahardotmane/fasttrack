package com.fasttrack.entities.plan;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Table(name = "plan")
@Entity
@Getter
@Setter
public class Plan {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Float price;

    @Column(columnDefinition = "JSON")
    private String data;

    @Column(name="active",columnDefinition = "TINYINT(1) default 1")
    private Boolean active;
}
