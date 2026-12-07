package ma.enset.transfer.query.handler;

import ma.enset.transfer.event.TransferCreatedEvent;
import ma.enset.transfer.event.TransferStatusUpdatedEvent;
import ma.enset.transfer.query.GetAllTransfersQuery;
import ma.enset.transfer.query.GetTransferByIdQuery;
import ma.enset.transfer.query.model.TransferReadModel;
import ma.enset.transfer.repository.TransferRepository;

import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransferQueryHandler {

    private final TransferRepository repository;

    public TransferQueryHandler(TransferRepository repository) {
        this.repository = repository;
    }

    // Projection après création
    @EventHandler
    public void on(TransferCreatedEvent event) {

        TransferReadModel transfer = new TransferReadModel(
                event.getId(),
                event.getSourceAccount(),
                event.getDestinationAccount(),
                event.getAmount(),
                event.getStatus()
        );

        repository.save(transfer);
    }

    // Projection après modification d'état
    @EventHandler
    public void on(TransferStatusUpdatedEvent event) {

        TransferReadModel transfer = repository.findById(event.getId())
                .orElseThrow(() -> new IllegalStateException(
                        "Virement introuvable dans la projection : " + event.getId()
                ));

        transfer.setStatus(event.getNewStatus());

        repository.save(transfer);
    }

    // Consulter tous les virements
    @QueryHandler
    public List<TransferReadModel> handle(GetAllTransfersQuery query) {
        return repository.findAll();
    }

    // Consulter un virement par ID
    @QueryHandler
    public TransferReadModel handle(GetTransferByIdQuery query) {

        return repository.findById(query.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Virement introuvable : " + query.getId()
                ));
    }
}