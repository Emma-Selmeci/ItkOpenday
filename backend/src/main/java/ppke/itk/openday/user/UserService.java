package ppke.itk.openday.user;

import ppke.itk.openday.user.dto.RegistrationRequest;
import ppke.itk.openday.user.dto.UserResponse;

public interface UserService {
    UserResponse registerCandidateUser(RegistrationRequest request);
}
