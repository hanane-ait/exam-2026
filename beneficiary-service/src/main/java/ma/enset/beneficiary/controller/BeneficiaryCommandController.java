
package ma.enset.beneficiary.controller;

import jakarta.validation.Valid;
import ma.enset.beneficiary.command.handler.BeneficiaryCommandService;
import ma.enset.beneficiary.dto.BeneficiaryResponse;
import ma.enset.beneficiary.dto.CreateBeneficiaryRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/beneficiaries")
public class BeneficiaryCommandController {

    private final BeneficiaryCommandService commandService;

    public BeneficiaryCommandController(
            BeneficiaryCommandService commandService) {

        this.commandService = commandService;
    }

    @PostMapping
    public ResponseEntity<BeneficiaryResponse> createBeneficiary(
            @Valid @RequestBody CreateBeneficiaryRequest request) {

        UUID id = commandService.createBeneficiary(request);

        BeneficiaryResponse response =
                new BeneficiaryResponse(
                        id,
                        request.getFirstName(),
                        request.getLastName(),
                        request.getRib(),
                        request.getPersonType()
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
