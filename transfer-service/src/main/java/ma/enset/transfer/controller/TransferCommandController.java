package ma.enset.transfer.controller;

import ma.enset.transfer.command.CreateTransferCommand;
import ma.enset.transfer.command.UpdateTransferStatusCommand;
import ma.enset.transfer.command.model.TransferStatus;
import ma.enset.transfer.dto.CreateTransferRequest;
import ma.enset.transfer.dto.UpdateTransferStatusRequest;

import jakarta.validation.Valid;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/transfers")
public class TransferCommandController {

    private final CommandGateway commandGateway;

    public TransferCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    // Créer un virement
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompletableFuture<Map<String, Object>> createTransfer(
            @Valid @RequestBody CreateTransferRequest request) {

        UUID id = UUID.randomUUID();

        CreateTransferCommand command = new CreateTransferCommand(
                id,
                request.getSourceAccount(),
                request.getDestinationAccount(),
                request.getAmount()
        );

        return commandGateway.<Object>send(command)
                .thenApply(result -> Map.of(
                        "id", id,
                        "status", TransferStatus.PENDING,
                        "message", "Virement créé avec succès"
                ));
    }

    // Modifier l'état d'un virement
    @PutMapping("/{id}/status")
    public CompletableFuture<Map<String, Object>> updateTransferStatus(
            @PathVariable("id") UUID id,
            @Valid @RequestBody UpdateTransferStatusRequest request) {

        UpdateTransferStatusCommand command =
                new UpdateTransferStatusCommand(id, request.getNewStatus());

        return commandGateway.<Object>send(command)
                .thenApply(result -> Map.of(
                        "id", id,
                        "newStatus", request.getNewStatus(),
                        "message", "État du virement mis à jour avec succès"
                ));
    }
}