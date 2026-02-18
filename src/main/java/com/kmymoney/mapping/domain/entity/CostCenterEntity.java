package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "cost_centers")
public class CostCenterEntity extends BaseEntity {
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
