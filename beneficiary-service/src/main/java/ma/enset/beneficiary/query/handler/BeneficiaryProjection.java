
package ma.enset.beneficiary.query.handler;

import ma.enset.beneficiary.domain.events.BeneficiaryCreatedEvent;
import ma.enset.beneficiary.query.model.BeneficiaryReadModel;
import ma.enset.beneficiary.query.repository.BeneficiaryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class BeneficiaryProjection {

    private final BeneficiaryRepository beneficiaryRepository;

    public BeneficiaryProjection(
            BeneficiaryRepository beneficiaryRepository) {

        this.beneficiaryRepository = beneficiaryRepository;
    }

    @EventHandler
    @Transactional
    public void on(BeneficiaryCreatedEvent event) {

        BeneficiaryReadModel beneficiary =
                new BeneficiaryReadModel(
                        event.getId(),
                        event.getFirstName(),
                        event.getLastName(),
                        event.getRib(),
                        event.getPersonType()
                );

        beneficiaryRepository.save(beneficiary);
    }
}
