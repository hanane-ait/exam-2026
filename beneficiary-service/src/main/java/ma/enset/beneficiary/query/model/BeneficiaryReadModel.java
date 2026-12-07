
package ma.enset.beneficiary.query.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import ma.enset.beneficiary.domain.enums.PersonType;

import java.util.UUID;

@Entity
@Table(name = "beneficiaries")
public class BeneficiaryReadModel {

    @Id
    private UUID id;

    private String firstName;

    private String lastName;

    private String rib;

    @Enumerated(EnumType.STRING)
    private PersonType personType;

    public BeneficiaryReadModel() {
    }

    public BeneficiaryReadModel(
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
