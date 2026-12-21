package com.martinatanasov.user;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.Instant;

public record UserDto(
        @JsonIgnore
        Long id,
        String userId,
        String email,
        String fullName,
        Boolean enabled,
        @JsonIgnore
        Long version,
        @JsonIgnore
        Instant createdDate,
        @JsonIgnore
        Instant modifiedDate) {
}
