package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;

@Entity
@Table(name = "online_job_messages")
public class OnlineJobMessageEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "online_job_id", nullable = false)
    private OnlineJobEntity onlineJob;

    @Column(name = "message_type", length = 64)
    private String messageType;

    @Column(name = "sender", length = 255)
    private String sender;

    @Column(name = "message", columnDefinition = "TEXT")
    private String message;

    @Column(name = "error_code", length = 128)
    private String errorCode;

    @Column(name = "timestamp")
    private OffsetDateTime timestamp;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public OnlineJobEntity getOnlineJob() { return onlineJob; }
    public void setOnlineJob(OnlineJobEntity onlineJob) { this.onlineJob = onlineJob; }
    public String getMessageType() { return messageType; }
    public void setMessageType(String messageType) { this.messageType = messageType; }
    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getErrorCode() { return errorCode; }
    public void setErrorCode(String errorCode) { this.errorCode = errorCode; }
    public OffsetDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(OffsetDateTime timestamp) { this.timestamp = timestamp; }
}
