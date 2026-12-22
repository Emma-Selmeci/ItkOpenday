package ppke.itk.openday.security;

import org.jspecify.annotations.NonNull;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import ppke.itk.openday.user.User;
import ppke.itk.openday.user.UserRole;

import java.util.Collection;
import java.util.List;

public record CustomUserDetails(User user) implements UserDetails {

    @Override
    public @NonNull Collection<? extends GrantedAuthority> getAuthorities() {
        if(user.getRole() == UserRole.SUPERUSER) {
            return List.of(
                    new SimpleGrantedAuthority("ROLE_SUPERUSER"),
                    new SimpleGrantedAuthority("ROLE_ADMIN")
            );
        }

        return List.of(
                new SimpleGrantedAuthority(
                        "ROLE_" + user.getRole().name()
                )
        );
    }

    @Override
    public @NonNull String getPassword() {
        return user.getPasswordHash();
    }

    @Override
    public @NonNull String getUsername() {
        return user.getEmail().getValue();
    }
}
