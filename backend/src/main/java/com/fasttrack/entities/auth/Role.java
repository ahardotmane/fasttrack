package com.fasttrack.entities.auth;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.util.HashSet;
import java.util.Set;

@Table(name = "role")
@Entity
@Getter
@Setter
@DynamicUpdate
@DynamicInsert
public class Role {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 100)
    private String code;

    @Column(length = 100)
    private String name;

    @Column(name="active",columnDefinition = "TINYINT(1) default 1")
    private Boolean active;

    @ManyToMany(cascade = CascadeType.MERGE, fetch = FetchType.EAGER)
    @JoinTable(name = "roles_privileges")
    private Set<Privilege> privileges = new HashSet<>();

    @Column(name="touchable",columnDefinition = "TINYINT(1) default 1")
    private Boolean touchable;
}
