package tech.hariprasath.authservice.dto;

import jakarta.validation.constraints.NotNull;

public record CompleteProfileRequest(
        @NotNull(message = "Address is Required") String address,
        @NotNull(message = "Mobile number is required") String phoneNumber,
        @NotNull(message = "Mention your specialization") String artisanSpecialization
) {
}
