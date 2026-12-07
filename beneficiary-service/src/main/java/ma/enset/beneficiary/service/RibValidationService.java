
package ma.enset.beneficiary.service;

import ma.enset.beneficiary.exception.InvalidRibException;
import org.springframework.stereotype.Service;

@Service
public class RibValidationService {

    public void validateRib(String rib) {

        if (!simulateRestRibValidation(rib)) {
            throw new InvalidRibException(
                    "RIB invalide : il doit contenir exactement 24 chiffres");
        }
    }

    /*
     * Simulation d'un appel REST vers un service bancaire
     * de validation des RIB.
     *
     * Cette méthode pourra être remplacée par un véritable
     * appel HTTP vers un service externe.
     */
    private boolean simulateRestRibValidation(String rib) {

        return rib != null && rib.matches("\\d{24}");
    }
}
