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
public class TourStopRepositoryTest {

    @Autowired
    OpenDayRepository openDayRepository;

    @Autowired
    LabTourRepository labTourRepository;

    @Autowired
    LabRepository labRepository;

    @Autowired
    TourStopRepository tourStopRepository;

    @Test
    void findsTourStopsInOrder() {
        OpenDay openDay = createOpenDay();
        LabTour labTour = createLabTour(openDay, 11);

        Lab lab1 = createLab("319-320");
        Lab lab2 = createLab("322");

        TourStop tourStop1 = new TourStop(labTour, lab1, 1);
        TourStop tourStop2 = new TourStop(labTour, lab2, 2);

        tourStopRepository.save(tourStop2);
        tourStopRepository.save(tourStop1);

        List<TourStop> result =
                tourStopRepository.findByLabTourIdOrderByStopOrderAsc(labTour.getId());

        assertThat(result)
                .extracting(TourStop::getId)
                .containsExactly(tourStop1.getId(), tourStop2.getId());
    }

    @Test
    void findsTourStopsBelongingOnlyToRequestedLabTour() {
        OpenDay openDay = createOpenDay();
        LabTour labTour1 = createLabTour(openDay, 11);
        LabTour labTour2 = createLabTour(openDay, 12);

        Lab lab = createLab("319-320");

        TourStop tourStopForTour1 = new TourStop(labTour1, lab, 1);
        TourStop tourStopForTour2 = new TourStop(labTour2, lab, 1);

        tourStopRepository.save(tourStopForTour1);
        tourStopRepository.save(tourStopForTour2);

        List<TourStop> result = tourStopRepository.findByLabTourIdOrderByStopOrderAsc(labTour1.getId());

        assertThat(result)
                .extracting(TourStop::getId)
                .containsExactly(tourStopForTour1.getId());
    }

    private OpenDay createOpenDay() {
        return openDayRepository.save(
                new OpenDay(LocalDate.of(2026, 11, 1))
        );
    }

    private LabTour createLabTour(OpenDay openDay, int hour) {
        return labTourRepository.save(
                new LabTour(
                        openDay,
                        LocalDateTime.of(2026, 11, 1, hour, 0),
                        20
                )
        );
    }

    private Lab createLab(String location) {
        return labRepository.save(new Lab(location, null));
    }
}
