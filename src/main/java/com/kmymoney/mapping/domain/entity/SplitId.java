package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class SplitId implements Serializable {
    @Column(name = "transaction_id", nullable = false, length = 64)
    private String transactionId;

    @Column(name = "id", nullable = false, length = 64)
    private String id;

    public SplitId() {
    }

    public SplitId(String transactionId, String id) {
        this.transactionId = transactionId;
        this.id = id;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SplitId splitId)) return false;
        return Objects.equals(transactionId, splitId.transactionId) && Objects.equals(id, splitId.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(transactionId, id);
    }
}
