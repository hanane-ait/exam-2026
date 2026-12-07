package ma.enset.transfer.event;

import ma.enset.transfer.command.model.TransferStatus;

import java.math.BigDecimal;
import java.util.UUID;

public class TransferCreatedEvent {

    private UUID id;
    private String sourceAccount;
    private String destinationAccount;
    private BigDecimal amount;
    private TransferStatus status;

    public TransferCreatedEvent() {
    }

    public TransferCreatedEvent(UUID id, String sourceAccount,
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
}