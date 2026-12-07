package ma.enset.transfer.query.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import ma.enset.transfer.command.model.TransferStatus;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "transfers")
public class TransferReadModel {

    @Id
    private UUID id;

    private String sourceAccount;
    private String destinationAccount;
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private TransferStatus status;

    public TransferReadModel() {
    }

    public TransferReadModel(UUID id, String sourceAccount,
                             String destinationAccount,
                             BigDecimal amount,
                             TransferStatus status) {
        this.id = id;
        this.sourceAccount = sourceAccount;
        this.destinationAccount = destinationAccount;
        this.amount = amount;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public String getSourceAccount() {
        return sourceAccount;
    }

    public String getDestinationAccount() {
        return destinationAccount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransferStatus getStatus() {
        return status;
    }

    public void setStatus(TransferStatus status) {
        this.status = status;
    }
}