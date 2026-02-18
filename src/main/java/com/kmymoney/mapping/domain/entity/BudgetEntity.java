package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "budgets")
public class BudgetEntity extends BaseEntity {
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "budget_start", nullable = false)
    private LocalDate budgetStart;

    @OneToMany(mappedBy = "budget", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<BudgetAccountGroupEntity> accountGroups = new ArrayList<>();

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getBudgetStart() { return budgetStart; }
    public void setBudgetStart(LocalDate budgetStart) { this.budgetStart = budgetStart; }
    public List<BudgetAccountGroupEntity> getAccountGroups() { return accountGroups; }
    public void setAccountGroups(List<BudgetAccountGroupEntity> accountGroups) { this.accountGroups = accountGroups; }
}
