package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "online_jobs")
public class OnlineJobEntity extends BaseEntity {
    @Column(name = "send_date")
    private OffsetDateTime sendDate;

    @Column(name = "bank_answer_date")
    private OffsetDateTime bankAnswerDate;

    @Column(name = "bank_answer_state", length = 64)
    private String bankAnswerState;

    @Column(name = "locked", nullable = false)
    private boolean locked;

    @Column(name = "task_type", length = 255)
    private String taskType;

    @Column(name = "task_payload", columnDefinition = "jsonb")
    private String taskPayload;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsible_account_id")
    private AccountEntity responsibleAccount;

    @OneToMany(mappedBy = "onlineJob", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<OnlineJobMessageEntity> messages = new ArrayList<>();

    public OffsetDateTime getSendDate() { return sendDate; }
    public void setSendDate(OffsetDateTime sendDate) { this.sendDate = sendDate; }
    public OffsetDateTime getBankAnswerDate() { return bankAnswerDate; }
    public void setBankAnswerDate(OffsetDateTime bankAnswerDate) { this.bankAnswerDate = bankAnswerDate; }
    public String getBankAnswerState() { return bankAnswerState; }
    public void setBankAnswerState(String bankAnswerState) { this.bankAnswerState = bankAnswerState; }
    public boolean isLocked() { return locked; }
    public void setLocked(boolean locked) { this.locked = locked; }
    public String getTaskType() { return taskType; }
    public void setTaskType(String taskType) { this.taskType = taskType; }
    public String getTaskPayload() { return taskPayload; }
    public void setTaskPayload(String taskPayload) { this.taskPayload = taskPayload; }
    public AccountEntity getResponsibleAccount() { return responsibleAccount; }
    public void setResponsibleAccount(AccountEntity responsibleAccount) { this.responsibleAccount = responsibleAccount; }
    public List<OnlineJobMessageEntity> getMessages() { return messages; }
    public void setMessages(List<OnlineJobMessageEntity> messages) { this.messages = messages; }
}
