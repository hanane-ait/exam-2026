package ma.enset.transfer.repository;

import ma.enset.transfer.query.model.TransferReadModel;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransferRepository
        extends JpaRepository<TransferReadModel, UUID> {
}