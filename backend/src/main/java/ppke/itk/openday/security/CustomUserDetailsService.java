package ppke.itk.openday.security;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ppke.itk.openday.user.Email;
import ppke.itk.openday.user.User;
import ppke.itk.openday.user.UserRepository;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public @NonNull UserDetails loadUserByUsername(@NonNull String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(Email.of(email)).orElseThrow(
                () -> new UsernameNotFoundException(
                        "User email not found " + email
                )
        );

        return new CustomUserDetails(user);
    }
}
