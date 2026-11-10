package ppke.itk.openday.user.dto;

import ppke.itk.openday.user.User;
import ppke.itk.openday.user.UserRole;

public record UserResponse(
        Long id,
        String email,
        UserRole role
) {
    public static UserResponse of(User user) {
        return new UserResponse(
                user.getId(),
                user.getEmail().getValue(),
                user.getRole()
        );
    }
}
