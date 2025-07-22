package com.fasttrack.entities.audit;

import com.fasttrack.entities.auth.User;
import com.fasttrack.utils.generator.LoggedUserGenerator;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.GenerationTime;
import org.hibernate.annotations.GeneratorType;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@MappedSuperclass
@Getter
@Setter
public class AbstractAudit {
    public Object getId(){
        return null;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by")
    @GeneratorType(type = LoggedUserGenerator.class,when = GenerationTime.ALWAYS)
    private User updatedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    @GeneratorType(type = LoggedUserGenerator.class,when = GenerationTime.INSERT)
    private User createdBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", length = 19)
    @CreationTimestamp
    private Date createdAt;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "updated_at", length = 19)
    @UpdateTimestamp
    private Date updatedAt;
}
