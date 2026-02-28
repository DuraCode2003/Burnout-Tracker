package duranka.bt.core.repository;

import duranka.bt.core.entity.DailyCheckIn;
import duranka.bt.core.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface DailyCheckInRepository extends JpaRepository<DailyCheckIn, UUID> {
    List<DailyCheckIn> findByStudentOrderByDateDesc(Student student);

    List<DailyCheckIn> findTop14ByStudentOrderByDateDesc(Student student);

    boolean existsByStudentAndDate(Student student, LocalDate date);
}
