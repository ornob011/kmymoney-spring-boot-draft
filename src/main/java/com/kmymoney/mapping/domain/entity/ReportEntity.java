package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "reports")
public class ReportEntity extends BaseEntity {
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "comment", columnDefinition = "TEXT")
    private String comment;

    @Column(name = "group_name", length = 255)
    private String groupName;

    @Column(name = "report_type", length = 64)
    private String reportType;

    @Column(name = "row_type", length = 64)
    private String rowType;

    @Column(name = "column_type", length = 64)
    private String columnType;

    @Column(name = "query_columns", length = 128)
    private String queryColumns;

    @Column(name = "date_lock", length = 64)
    private String dateLock;

    @Column(name = "data_lock", length = 64)
    private String dataLock;

    @Column(name = "include_schedules")
    private boolean includeSchedules;

    @Column(name = "include_transfers")
    private boolean includeTransfers;

    @Column(name = "include_budget_actuals")
    private boolean includeBudgetActuals;

    @Column(name = "include_unused_accounts")
    private boolean includeUnusedAccounts;

    @Column(name = "include_forecast")
    private boolean includeForecast;

    @Column(name = "evaluation_date")
    private LocalDate evaluationDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "budget_id")
    private BudgetEntity budget;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "report_accounts",
            joinColumns = @JoinColumn(name = "report_id"),
            inverseJoinColumns = @JoinColumn(name = "account_id"))
    private Set<AccountEntity> accounts = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "report_categories",
            joinColumns = @JoinColumn(name = "report_id"),
            inverseJoinColumns = @JoinColumn(name = "account_id"))
    private Set<AccountEntity> categories = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "report_payees",
            joinColumns = @JoinColumn(name = "report_id"),
            inverseJoinColumns = @JoinColumn(name = "payee_id"))
    private Set<PayeeEntity> payees = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "report_tags",
            joinColumns = @JoinColumn(name = "report_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id"))
    private Set<TagEntity> tags = new HashSet<>();

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }
    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }
    public String getRowType() { return rowType; }
    public void setRowType(String rowType) { this.rowType = rowType; }
    public String getColumnType() { return columnType; }
    public void setColumnType(String columnType) { this.columnType = columnType; }
    public String getQueryColumns() { return queryColumns; }
    public void setQueryColumns(String queryColumns) { this.queryColumns = queryColumns; }
    public String getDateLock() { return dateLock; }
    public void setDateLock(String dateLock) { this.dateLock = dateLock; }
    public String getDataLock() { return dataLock; }
    public void setDataLock(String dataLock) { this.dataLock = dataLock; }
    public boolean isIncludeSchedules() { return includeSchedules; }
    public void setIncludeSchedules(boolean includeSchedules) { this.includeSchedules = includeSchedules; }
    public boolean isIncludeTransfers() { return includeTransfers; }
    public void setIncludeTransfers(boolean includeTransfers) { this.includeTransfers = includeTransfers; }
    public boolean isIncludeBudgetActuals() { return includeBudgetActuals; }
    public void setIncludeBudgetActuals(boolean includeBudgetActuals) { this.includeBudgetActuals = includeBudgetActuals; }
    public boolean isIncludeUnusedAccounts() { return includeUnusedAccounts; }
    public void setIncludeUnusedAccounts(boolean includeUnusedAccounts) { this.includeUnusedAccounts = includeUnusedAccounts; }
    public boolean isIncludeForecast() { return includeForecast; }
    public void setIncludeForecast(boolean includeForecast) { this.includeForecast = includeForecast; }
    public LocalDate getEvaluationDate() { return evaluationDate; }
    public void setEvaluationDate(LocalDate evaluationDate) { this.evaluationDate = evaluationDate; }
    public BudgetEntity getBudget() { return budget; }
    public void setBudget(BudgetEntity budget) { this.budget = budget; }
    public Set<AccountEntity> getAccounts() { return accounts; }
    public void setAccounts(Set<AccountEntity> accounts) { this.accounts = accounts; }
    public Set<AccountEntity> getCategories() { return categories; }
    public void setCategories(Set<AccountEntity> categories) { this.categories = categories; }
    public Set<PayeeEntity> getPayees() { return payees; }
    public void setPayees(Set<PayeeEntity> payees) { this.payees = payees; }
    public Set<TagEntity> getTags() { return tags; }
    public void setTags(Set<TagEntity> tags) { this.tags = tags; }
}
