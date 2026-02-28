package duranka.bt.core.repository;

import duranka.bt.core.entity.Alert;
import duranka.bt.core.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AlertRepository extends JpaRepository<Alert, UUID> {
    List<Alert> findByStudentOrderByCreatedAtDesc(Student student);

    List<Alert> findByStudentAndResolvedFalse(Student student);
}
