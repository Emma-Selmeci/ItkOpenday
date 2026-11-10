package ppke.itk.openday;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class LabTourRepositoryTest {

    @Autowired
    LabTourRepository labTourRepository;

    @Autowired
    OpenDayRepository openDayRepository;

    @Test
    void findsToursBelongingOnlyToRequestedOpenDay() {
        OpenDay firstDay = new OpenDay(LocalDate.of(2027,1,1));
        OpenDay secondDay = new OpenDay(LocalDate.of(2028,1,1));

        openDayRepository.save(firstDay);
        openDayRepository.save(secondDay);

        LabTour firstTour = new LabTour(
                firstDay,
                LocalDateTime.of(2027,1,1,10,0),
                20
        );

        LabTour secondTour = new LabTour(
                secondDay,
                LocalDateTime.of(2028,1,1,10,0),
                20
        );

        labTourRepository.save(firstTour);
        labTourRepository.save(secondTour);

        List<LabTour> result = labTourRepository.findByOpenDayId(firstDay.getId());

        assertThat(result)
                .extracting(LabTour::getId)
                .containsExactly(firstTour.getId());
    }
}
