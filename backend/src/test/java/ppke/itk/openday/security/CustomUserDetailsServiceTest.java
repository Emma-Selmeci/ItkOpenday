package ppke.itk.openday.security;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import ppke.itk.openday.user.Email;
import ppke.itk.openday.user.User;
import ppke.itk.openday.user.UserRepository;
import ppke.itk.openday.user.UserRole;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CustomUserDetailsServiceTest {
    @Mock
    UserRepository userRepository;

    @InjectMocks
    CustomUserDetailsService userDetailsService;

    private static final String EXAMPLE_EMAIL_STRING = "firstname.lastname@example.com";
    private static final Email EXAMPLE_EMAIL = Email.of(EXAMPLE_EMAIL_STRING);
    private static final String EXAMPLE_HASH = "HASH";
    private static final User EXAMPLE_USER = new User(
            EXAMPLE_EMAIL, EXAMPLE_HASH, UserRole.CANDIDATE
    );

    @Test
    void loadsUserByEmail() {
        when(userRepository.findByEmail(EXAMPLE_EMAIL))
                .thenReturn(Optional.of(EXAMPLE_USER));

        UserDetails result = userDetailsService.loadUserByUsername(EXAMPLE_EMAIL_STRING);

        assertThat(result)
                .isInstanceOf(CustomUserDetails.class);

        assertThat(((CustomUserDetails) result).user())
                .isEqualTo(EXAMPLE_USER);

        verify(userRepository).findByEmail(EXAMPLE_EMAIL);
    }

    @Test
    void throwsWhenUserDoesntExist() {
        when(userRepository.findByEmail(EXAMPLE_EMAIL))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> userDetailsService.loadUserByUsername(EXAMPLE_EMAIL_STRING))
                .isInstanceOf(UsernameNotFoundException.class);

        verify(userRepository).findByEmail(EXAMPLE_EMAIL);
    }
}
