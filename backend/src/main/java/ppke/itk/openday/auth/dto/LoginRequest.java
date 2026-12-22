package ppke.itk.openday.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import ppke.itk.openday.user.Email;

public record LoginRequest(
        @NotBlank
        @Size(max = Email.MAX_LENGTH)
        String email,

        @NotBlank
        @Size(max = 72)
        String password
) {}
