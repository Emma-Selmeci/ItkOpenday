package ppke.itk.openday;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OpenDayController.class)
public class OpenDayControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OpenDayRepository openDayRepository;

    @MockitoBean
    private LabTourRepository labTourRepository;

    @Test
    void getOpenDayReturnsOpenDaysAsJson() throws Exception {
        when(openDayRepository.findAll())
                .thenReturn(List.of(
                    new OpenDay(LocalDate.of(2026,11,20))
                ));

        mockMvc.perform(get("/api/open-days"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].date").value("2026-11-20"));

        verify(openDayRepository).findAll();
    }
}
