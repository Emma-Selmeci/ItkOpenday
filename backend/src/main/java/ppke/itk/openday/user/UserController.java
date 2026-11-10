package ppke.itk.openday.user;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ppke.itk.openday.user.dto.RegistrationRequest;
import ppke.itk.openday.user.dto.UserResponse;

import java.net.URI;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerCandidateUser(@Valid @RequestBody RegistrationRequest request) {
        UserResponse response = userService.registerCandidateUser(request);

        URI location = URI.create("/api/users/" + response.id());

        return ResponseEntity
                .created(location)
                .body(response);
    }
}
