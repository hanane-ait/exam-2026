
package ma.enset.beneficiary.domain;

import ma.enset.beneficiary.command.CreateBeneficiaryCommand;
import ma.enset.beneficiary.domain.events.BeneficiaryCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.UUID;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private UUID id;

    private String firstName;
    private String lastName;
    private String rib;

    public BeneficiaryAggregate() {
        // Constructeur utilisé par Axon pour reconstruire l'aggregate.
    }

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {

        if (command.getId() == null) {
            throw new IllegalArgumentException(
                    "L'identifiant du bénéficiaire est obligatoire");
        }

        if (command.getFirstName() == null
                || command.getFirstName().isBlank()) {
            throw new IllegalArgumentException("Le prénom est obligatoire");
        }

        if (command.getLastName() == null
                || command.getLastName().isBlank()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }

        if (command.getRib() == null || command.getRib().isBlank()) {
            throw new IllegalArgumentException("Le RIB est obligatoire");
        }

        if (command.getPersonType() == null) {
            throw new IllegalArgumentException(
                    "Le type de personne est obligatoire");
        }

        apply(new BeneficiaryCreatedEvent(
                command.getId(),
                command.getFirstName(),
                command.getLastName(),
                command.getRib(),
                command.getPersonType()
        ));
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {

        this.id = event.getId();
        this.firstName = event.getFirstName();
        this.lastName = event.getLastName();
        this.rib = event.getRib();
    }
}
