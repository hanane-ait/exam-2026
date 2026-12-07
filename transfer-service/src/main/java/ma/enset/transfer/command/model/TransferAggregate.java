
package ma.enset.transfer.command.model;

import ma.enset.transfer.command.CreateTransferCommand;
import ma.enset.transfer.command.UpdateTransferStatusCommand;
import ma.enset.transfer.event.TransferCreatedEvent;
import ma.enset.transfer.event.TransferStatusUpdatedEvent;
import ma.enset.transfer.exception.InvalidTransferException;
import ma.enset.transfer.exception.InvalidTransferStatusException;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.util.UUID;

@Aggregate
public class TransferAggregate {

    @AggregateIdentifier
    private UUID id;

    private String sourceAccount;
    private String destinationAccount;
    private BigDecimal amount;
    private TransferStatus status;

    // Constructeur obligatoire pour Axon
    public TransferAggregate() {
    }

    // Commande de création d'un virement
    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {

        // Vérification du montant
        if (command.getAmount() == null ||
                command.getAmount().compareTo(new BigDecimal("100")) <= 0) {

            throw new InvalidTransferException(
                    "Le montant doit être strictement supérieur à 100 DH"
            );
        }

        // Vérification du compte source
        if (command.getSourceAccount() == null ||
                command.getSourceAccount().isBlank()) {

            throw new InvalidTransferException(
                    "Le compte source est obligatoire"
            );
        }

        // Vérification du compte destination
        if (command.getDestinationAccount() == null ||
                command.getDestinationAccount().isBlank()) {

            throw new InvalidTransferException(
                    "Le compte destination est obligatoire"
            );
        }

        // Vérification que les deux comptes sont différents
        if (command.getSourceAccount().equals(command.getDestinationAccount())) {

            throw new InvalidTransferException(
                    "Le compte source et le compte destination doivent être différents"
            );
        }

        // Vérification du solde du compte source
        if (!checkBalance(command.getSourceAccount(), command.getAmount())) {

            throw new InvalidTransferException(
                    "Solde insuffisant pour effectuer ce virement"
            );
        }

        // Création du virement avec le statut initial PENDING
        AggregateLifecycle.apply(
                new TransferCreatedEvent(
                        command.getId(),
                        command.getSourceAccount(),
                        command.getDestinationAccount(),
                        command.getAmount(),
                        TransferStatus.PENDING
                )
        );
    }

    // Commande de modification du statut
    @CommandHandler
    public void handle(UpdateTransferStatusCommand command) {

        if (command.getNewStatus() == null) {
            throw new InvalidTransferStatusException(
                    "Le nouveau statut est obligatoire"
            );
        }

        if (!isTransitionAllowed(status, command.getNewStatus())) {

            throw new InvalidTransferStatusException(
                    "Transition interdite : " + status +
                            " vers " + command.getNewStatus()
            );
        }

        AggregateLifecycle.apply(
                new TransferStatusUpdatedEvent(
                        id,
                        status,
                        command.getNewStatus()
                )
        );
    }

    // Simulation de vérification du solde
    private boolean checkBalance(String sourceAccount, BigDecimal amount) {

        // Solde simulé : 10 000 DH
        BigDecimal simulatedBalance = new BigDecimal("10000");

        return simulatedBalance.compareTo(amount) >= 0;
    }

    // Vérification des transitions autorisées
    private boolean isTransitionAllowed(
            TransferStatus currentStatus,
            TransferStatus newStatus) {

        if (currentStatus == null || newStatus == null) {
            return false;
        }

        return switch (currentStatus) {

            case PENDING ->
                    newStatus == TransferStatus.COMPLETED ||
                            newStatus == TransferStatus.CANCELLED;

            case COMPLETED, CANCELLED -> false;
        };
    }

    // Reconstruction de l'état après création du virement
    @org.axonframework.eventsourcing.EventSourcingHandler
    public void on(TransferCreatedEvent event) {

        this.id = event.getId();
        this.sourceAccount = event.getSourceAccount();
        this.destinationAccount = event.getDestinationAccount();
        this.amount = event.getAmount();
        this.status = event.getStatus();
    }

    // Reconstruction de l'état après modification du statut
    @org.axonframework.eventsourcing.EventSourcingHandler
    public void on(TransferStatusUpdatedEvent event) {

        this.status = event.getNewStatus();
    }
}
