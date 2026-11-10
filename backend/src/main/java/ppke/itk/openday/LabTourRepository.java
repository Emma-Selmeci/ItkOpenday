package ppke.itk.openday;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabTourRepository extends JpaRepository<LabTour, Long> {

    List<LabTour> findByOpenDayId(Long openDayId);
}
