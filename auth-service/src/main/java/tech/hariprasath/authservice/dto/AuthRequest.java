package tech.hariprasath.authservice.dto;

import jakarta.validation.constraints.NotNull;

public record AuthRequest(
        @NotNull(message = "Email id is must to authenticate") String email,
        @NotNull(message = "Enter your password") String password
) {
}
