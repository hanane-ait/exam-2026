
package ma.enset.beneficiary.query;

import java.util.UUID;

public class GetBeneficiaryByIdQuery {

    private UUID id;

    public GetBeneficiaryByIdQuery() {
    }

    public GetBeneficiaryByIdQuery(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }
}
