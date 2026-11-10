package ppke.itk.openday.user;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    private UserRepository userRepository;

    @Test
    void returnsUserResponseOnSuccessfulRequest() {}

    @Test
    void returnsProblemDetailsOnError() {}
}
