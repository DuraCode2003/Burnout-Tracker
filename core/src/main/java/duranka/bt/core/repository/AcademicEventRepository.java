package duranka.bt.core.repository;

import duranka.bt.core.entity.AcademicEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface AcademicEventRepository extends JpaRepository<AcademicEvent, UUID> {
    List<AcademicEvent> findByUniversityIdAndDateBetween(String universityId, LocalDate startDate, LocalDate endDate);
}
