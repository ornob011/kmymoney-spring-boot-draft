package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "budget_account_groups")
public class BudgetAccountGroupEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "budget_id", nullable = false)
    private BudgetEntity budget;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private AccountEntity account;

    @Column(name = "budget_subaccounts", nullable = false)
    private boolean budgetSubaccounts;

    @Column(name = "budget_level", nullable = false, length = 64)
    private String budgetLevel;

    @Column(name = "budget_type", nullable = false, length = 64)
    private String budgetType;

    @OneToMany(mappedBy = "accountGroup", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<BudgetPeriodEntity> periods = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public BudgetEntity getBudget() { return budget; }
    public void setBudget(BudgetEntity budget) { this.budget = budget; }
    public AccountEntity getAccount() { return account; }
    public void setAccount(AccountEntity account) { this.account = account; }
    public boolean isBudgetSubaccounts() { return budgetSubaccounts; }
    public void setBudgetSubaccounts(boolean budgetSubaccounts) { this.budgetSubaccounts = budgetSubaccounts; }
    public String getBudgetLevel() { return budgetLevel; }
    public void setBudgetLevel(String budgetLevel) { this.budgetLevel = budgetLevel; }
    public String getBudgetType() { return budgetType; }
    public void setBudgetType(String budgetType) { this.budgetType = budgetType; }
    public List<BudgetPeriodEntity> getPeriods() { return periods; }
    public void setPeriods(List<BudgetPeriodEntity> periods) { this.periods = periods; }
}
