package com.omerfarukyerlikaya.linkbox.common;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import java.time.LocalDate;


@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@MappedSuperclass
public abstract class BaseEntity {

    @Column(name = "created_at")
    protected LocalDate createdAt;
    @Column(name = "created_at")
    protected String createdBy;

    @Column(name = "updated_by")
    protected String updatedBy;

    @Column(name = "updatd_at")
    protected  LocalDate updateAt;


    @PrePersist
    public void prePersist() {
        this.createdAt= LocalDate.now();
        createdBy="System";
    }

    @PreUpdate
    public void preUpdate() {
        this.updateAt=LocalDate.now();
        updatedBy = "System";
    }

}
