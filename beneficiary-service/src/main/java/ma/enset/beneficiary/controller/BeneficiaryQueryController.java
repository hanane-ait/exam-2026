
package ma.enset.beneficiary.controller;

import ma.enset.beneficiary.dto.BeneficiaryResponse;
import ma.enset.beneficiary.query.GetAllBeneficiariesQuery;
import ma.enset.beneficiary.query.GetBeneficiaryByIdQuery;
import ma.enset.beneficiary.query.model.BeneficiaryReadModel;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/beneficiaries")
public class BeneficiaryQueryController {

    private final QueryGateway queryGateway;

    public BeneficiaryQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public CompletableFuture<List<BeneficiaryResponse>> getAllBeneficiaries() {

        return queryGateway.query(
                new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(BeneficiaryReadModel.class)
        ).thenApply(beneficiaries ->
                beneficiaries.stream()
                        .map(this::toResponse)
                        .toList()
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<BeneficiaryResponse> getBeneficiaryById(
            @PathVariable("id") UUID id) {

        return queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(BeneficiaryReadModel.class)
        ).thenApply(this::toResponse);
    }

    private BeneficiaryResponse toResponse(
            BeneficiaryReadModel beneficiary) {

        return new BeneficiaryResponse(
                beneficiary.getId(),
                beneficiary.getFirstName(),
                beneficiary.getLastName(),
                beneficiary.getRib(),
                beneficiary.getPersonType()
        );
    }
}
