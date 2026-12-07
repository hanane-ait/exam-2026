package ma.enset.transfer.command;

import ma.enset.transfer.command.model.TransferStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.UUID;

public class UpdateTransferStatusCommand {

    @TargetAggregateIdentifier
    private UUID id;

    private TransferStatus newStatus;

    public UpdateTransferStatusCommand() {
    }

    public UpdateTransferStatusCommand(UUID id, TransferStatus newStatus) {
        this.id = id;
        this.newStatus = newStatus;
    }

    public UUID getId() {
        return id;
    }

    public TransferStatus getNewStatus() {
        return newStatus;
    }
}