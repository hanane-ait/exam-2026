package ma.enset.transfer.query;

import java.util.UUID;

public class GetTransferByIdQuery {

    private UUID id;

    public GetTransferByIdQuery() {
    }

    public GetTransferByIdQuery(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }
}