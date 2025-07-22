package com.fasttrack.entities.auth;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Table(name = "privilege")
@Entity
@Getter
@Setter
public class Privilege {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 100)
    private String code;

    @Column(length = 100)
    private String name;
}