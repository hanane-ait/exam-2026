package ma.enset.transfer.controller;

import ma.enset.transfer.dto.TransferResponse;
import ma.enset.transfer.query.GetAllTransfersQuery;
import ma.enset.transfer.query.GetTransferByIdQuery;
import ma.enset.transfer.query.model.TransferReadModel;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/transfers")
public class TransferQueryController {

    private final QueryGateway queryGateway;

    public TransferQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    // Consulter tous les virements
    @GetMapping
    public CompletableFuture<List<TransferResponse>> getAllTransfers() {

        return queryGateway.query(
                new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(TransferReadModel.class)
        ).thenApply(transfers ->
                transfers.stream()
                        .map(this::toResponse)
                        .toList()
        );
    }

    // Consulter un virement par ID
    @GetMapping("/{id}")
    public CompletableFuture<TransferResponse> getTransferById(
            @PathVariable("id") UUID id) {

        return queryGateway.query(
                new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(TransferReadModel.class)
        ).thenApply(this::toResponse);
    }

    private TransferResponse toResponse(TransferReadModel transfer) {

        return new TransferResponse(
                transfer.getId(),
                transfer.getSourceAccount(),
                transfer.getDestinationAccount(),
                transfer.getAmount(),
                transfer.getStatus()
        );
    }
}