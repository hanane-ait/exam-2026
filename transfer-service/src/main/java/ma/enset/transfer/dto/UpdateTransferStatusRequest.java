package ma.enset.transfer.dto;

import jakarta.validation.constraints.NotNull;
import ma.enset.transfer.command.model.TransferStatus;

public class UpdateTransferStatusRequest {

    @NotNull(message = "Le nouvel état est obligatoire")
    private TransferStatus newStatus;

    public UpdateTransferStatusRequest() {
    }

    public TransferStatus getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(TransferStatus newStatus) {
        this.newStatus = newStatus;
    }
}