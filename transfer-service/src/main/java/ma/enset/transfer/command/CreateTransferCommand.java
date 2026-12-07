package ma.enset.transfer.command;

import java.math.BigDecimal;
import java.util.UUID;

public class CreateTransferCommand {

    private UUID id;
    private String sourceAccount;
    private String destinationAccount;
    private BigDecimal amount;

    public CreateTransferCommand() {
    }

    public CreateTransferCommand(UUID id, String sourceAccount,
                                 String destinationAccount, BigDecimal amount) {
        this.id = id;
        this.sourceAccount = sourceAccount;
        this.destinationAccount = destinationAccount;
        this.amount = amount;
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
}