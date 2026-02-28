package duranka.bt.core.service;

import duranka.bt.core.entity.Student;
import duranka.bt.core.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student getStudentById(UUID id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
    }

    @Transactional
    public void updateBaseline(UUID studentId, double avgEnergy, double avgMood, double avgSleep) {
        Student student = getStudentById(studentId);
        student.setBaselineEnergy(avgEnergy);
        student.setBaselineMood(avgMood);
        student.setBaselineSleep(avgSleep);
        student.setBaselineEstablished(true);
        studentRepository.save(student);
    }
}
