package ma.enset.transfer.event;

import ma.enset.transfer.command.model.TransferStatus;

import java.util.UUID;

public class TransferStatusUpdatedEvent {

    private UUID id;
    private TransferStatus oldStatus;
    private TransferStatus newStatus;

    public TransferStatusUpdatedEvent() {
    }

    public TransferStatusUpdatedEvent(UUID id,
                                      TransferStatus oldStatus,
                                      TransferStatus newStatus) {
        this.id = id;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
    }

    public UUID getId() {
        return id;
    }

    public TransferStatus getOldStatus() {
        return oldStatus;
    }

    public TransferStatus getNewStatus() {
        return newStatus;
    }
}