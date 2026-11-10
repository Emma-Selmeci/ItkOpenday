package ppke.itk.openday;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TourStopRepository extends JpaRepository<TourStop, Long> {
    List<TourStop> findByLabTourIdOrderByStopOrderAsc(Long labTourId);
}
