
package ma.enset.beneficiary.query.handler;

import ma.enset.beneficiary.exception.BeneficiaryNotFoundException;
import ma.enset.beneficiary.query.GetAllBeneficiariesQuery;
import ma.enset.beneficiary.query.GetBeneficiaryByIdQuery;
import ma.enset.beneficiary.query.model.BeneficiaryReadModel;
import ma.enset.beneficiary.query.repository.BeneficiaryRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class BeneficiaryQueryHandler {

    private final BeneficiaryRepository beneficiaryRepository;

    public BeneficiaryQueryHandler(
            BeneficiaryRepository beneficiaryRepository) {

        this.beneficiaryRepository = beneficiaryRepository;
    }

    @QueryHandler
    public List<BeneficiaryReadModel> handle(
            GetAllBeneficiariesQuery query) {

        return beneficiaryRepository.findAll();
    }

    @QueryHandler
    public BeneficiaryReadModel handle(
            GetBeneficiaryByIdQuery query) {

        UUID id = query.getId();

        return beneficiaryRepository.findById(id)
                .orElseThrow(() ->
                        new BeneficiaryNotFoundException(
                                "Bénéficiaire introuvable : " + id
                        )
                );
    }
}
