
package ma.enset.beneficiary.query.repository;

import ma.enset.beneficiary.query.model.BeneficiaryReadModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BeneficiaryRepository
        extends JpaRepository<BeneficiaryReadModel, UUID> {
}
