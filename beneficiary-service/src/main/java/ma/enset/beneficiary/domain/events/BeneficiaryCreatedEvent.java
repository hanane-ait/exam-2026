
package ma.enset.beneficiary.domain.events;

import ma.enset.beneficiary.domain.enums.PersonType;

import java.util.UUID;

public class BeneficiaryCreatedEvent {

    private UUID id;
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;

    public BeneficiaryCreatedEvent() {
    }

    public BeneficiaryCreatedEvent(
            UUID id,
            String firstName,
            String lastName,
            String rib,
            PersonType personType) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.rib = rib;
        this.personType = personType;
    }

    public UUID getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getRib() {
        return rib;
    }

    public PersonType getPersonType() {
        return personType;
    }
}
