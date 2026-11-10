package ppke.itk.openday.user;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ppke.itk.openday.user.dto.RegistrationRequest;
import ppke.itk.openday.user.dto.UserResponse;
import ppke.itk.openday.user.exception.EmailAlreadyRegisteredException;
import ppke.itk.openday.user.exception.MalformedEmailException;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse registerCandidateUser(RegistrationRequest request) {
        Email requestEmail = createAndValidateEmail(request.email());
        User capturedUser = insertUserIntoDb(
                requestEmail,
                request.password(),
                UserRole.CANDIDATE
        );
        return UserResponse.of(capturedUser);
    }

    private Email createAndValidateEmail(String emailString) {
        Email email = createEmailOrThrow(emailString);
        checkForDuplicateEmail(email);
        return email;
    }

    private Email createEmailOrThrow(String emailString) {
        try {
            return Email.of(emailString);
        } catch (IllegalArgumentException exception) {
            throw new MalformedEmailException();
        }
    }

    private void checkForDuplicateEmail(Email email) {
        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyRegisteredException();
        }
    }

    private User insertUserIntoDb(Email email, String password, UserRole role) {
        return userRepository.saveAndFlush(new User(
                email,
                passwordEncoder.encode(password),
                role
        ));
    }
}
