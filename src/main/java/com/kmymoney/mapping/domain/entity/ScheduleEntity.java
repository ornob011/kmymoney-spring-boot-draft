package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "schedules")
public class ScheduleEntity extends BaseEntity {
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "occurrence", nullable = false, length = 64)
    private String occurrence;

    @Column(name = "occurrence_multiplier", nullable = false)
    private Integer occurrenceMultiplier;

    @Column(name = "schedule_type", nullable = false, length = 64)
    private String scheduleType;

    @Column(name = "payment_type", nullable = false, length = 64)
    private String paymentType;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "fixed", nullable = false)
    private boolean fixed;

    @Column(name = "last_day_in_month", nullable = false)
    private boolean lastDayInMonth;

    @Column(name = "auto_enter", nullable = false)
    private boolean autoEnter;

    @Column(name = "last_payment")
    private LocalDate lastPayment;

    @Column(name = "weekend_option", length = 64)
    private String weekendOption;

    @Column(name = "recorded_payments", columnDefinition = "jsonb")
    private String recordedPaymentsJson;

    @Column(name = "transaction_payload", columnDefinition = "jsonb")
    private String transactionPayload;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "schedule_kvp", joinColumns = @JoinColumn(name = "schedule_id"))
    @MapKeyColumn(name = "k", length = 128)
    @Column(name = "v", columnDefinition = "TEXT")
    private Map<String, String> kvp = new HashMap<>();

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getOccurrence() { return occurrence; }
    public void setOccurrence(String occurrence) { this.occurrence = occurrence; }
    public Integer getOccurrenceMultiplier() { return occurrenceMultiplier; }
    public void setOccurrenceMultiplier(Integer occurrenceMultiplier) { this.occurrenceMultiplier = occurrenceMultiplier; }
    public String getScheduleType() { return scheduleType; }
    public void setScheduleType(String scheduleType) { this.scheduleType = scheduleType; }
    public String getPaymentType() { return paymentType; }
    public void setPaymentType(String paymentType) { this.paymentType = paymentType; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public boolean isFixed() { return fixed; }
    public void setFixed(boolean fixed) { this.fixed = fixed; }
    public boolean isLastDayInMonth() { return lastDayInMonth; }
    public void setLastDayInMonth(boolean lastDayInMonth) { this.lastDayInMonth = lastDayInMonth; }
    public boolean isAutoEnter() { return autoEnter; }
    public void setAutoEnter(boolean autoEnter) { this.autoEnter = autoEnter; }
    public LocalDate getLastPayment() { return lastPayment; }
    public void setLastPayment(LocalDate lastPayment) { this.lastPayment = lastPayment; }
    public String getWeekendOption() { return weekendOption; }
    public void setWeekendOption(String weekendOption) { this.weekendOption = weekendOption; }
    public String getRecordedPaymentsJson() { return recordedPaymentsJson; }
    public void setRecordedPaymentsJson(String recordedPaymentsJson) { this.recordedPaymentsJson = recordedPaymentsJson; }
    public String getTransactionPayload() { return transactionPayload; }
    public void setTransactionPayload(String transactionPayload) { this.transactionPayload = transactionPayload; }
    public Map<String, String> getKvp() { return kvp; }
    public void setKvp(Map<String, String> kvp) { this.kvp = kvp; }
}
