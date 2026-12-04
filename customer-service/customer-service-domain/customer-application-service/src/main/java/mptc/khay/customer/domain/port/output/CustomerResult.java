package mptc.khay.customer.domain.port.output;

import java.util.UUID;

public record CustomerResult(
        UUID id,
        String familyName,
        String givenName,
        String email,
        String phoneNumber
) {
}
