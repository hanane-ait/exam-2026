
package ma.enset.beneficiary.command.handler;

import ma.enset.beneficiary.command.CreateBeneficiaryCommand;
import ma.enset.beneficiary.domain.enums.PersonType;
import ma.enset.beneficiary.dto.CreateBeneficiaryRequest;
import ma.enset.beneficiary.service.RibValidationService;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BeneficiaryCommandService {

    private final CommandGateway commandGateway;
    private final RibValidationService ribValidationService;

    public BeneficiaryCommandService(
            CommandGateway commandGateway,
            RibValidationService ribValidationService) {

        this.commandGateway = commandGateway;
        this.ribValidationService = ribValidationService;
    }

    public UUID createBeneficiary(CreateBeneficiaryRequest request) {

        // 1. Vérifier le RIB
        ribValidationService.validateRib(request.getRib());

        // 2. Générer un identifiant unique
        UUID beneficiaryId = UUID.randomUUID();

        // 3. Construire la commande
        CreateBeneficiaryCommand command =
                new CreateBeneficiaryCommand(
                        beneficiaryId,
                        request.getFirstName(),
                        request.getLastName(),
                        request.getRib(),
                        request.getPersonType()
                );

        // 4. Envoyer la commande à Axon
        commandGateway.sendAndWait(command);

        return beneficiaryId;
    }
}
