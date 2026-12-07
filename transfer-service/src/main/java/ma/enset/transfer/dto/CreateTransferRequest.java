package ma.enset.transfer.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Digits;

import java.math.BigDecimal;

public class CreateTransferRequest {

    @NotBlank(message = "Le compte source est obligatoire")
    private String sourceAccount;

    @NotBlank(message = "Le compte destinataire est obligatoire")
    private String destinationAccount;

    @NotNull(message = "Le montant est obligatoire")
    @DecimalMin(value = "100.00", inclusive = false,
            message = "Le montant doit être strictement supérieur à 100 DH")
    @Digits(integer = 12, fraction = 2,
            message = "Le montant doit comporter au maximum deux décimales")
    private BigDecimal amount;

    public CreateTransferRequest() {
    }

    public String getSourceAccount() {
        return sourceAccount;
    }

    public void setSourceAccount(String sourceAccount) {
        this.sourceAccount = sourceAccount;
    }

    public String getDestinationAccount() {
        return destinationAccount;
    }

    public void setDestinationAccount(String destinationAccount) {
        this.destinationAccount = destinationAccount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}