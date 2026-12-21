package com.martinatanasov.user;

import java.time.Instant;

public record UserDto(Long id,
                      String userId,
                      String email,
                      String fullName,
                      Boolean enabled,
                      Long version,
                      Instant creationDate,
                      Instant modifyDate) {
}
