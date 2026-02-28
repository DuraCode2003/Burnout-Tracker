package duranka.bt.core.controller;

import duranka.bt.core.entity.Alert;
import duranka.bt.core.entity.DailyCheckIn;
import duranka.bt.core.entity.Student;
import duranka.bt.core.repository.AlertRepository;
import duranka.bt.core.repository.DailyCheckInRepository;
import duranka.bt.core.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    private final StudentService studentService;
    private final DailyCheckInRepository checkInRepository;
    private final AlertRepository alertRepository;

    public DashboardController(StudentService studentService,
            DailyCheckInRepository checkInRepository,
            AlertRepository alertRepository) {
        this.studentService = studentService;
        this.checkInRepository = checkInRepository;
        this.alertRepository = alertRepository;
    }

    @GetMapping("/{studentId}/timeline")
    public ResponseEntity<List<DailyCheckIn>> getTimeline(@PathVariable UUID studentId) {
        Student student = studentService.getStudentById(studentId);
        return ResponseEntity.ok(checkInRepository.findByStudentOrderByDateDesc(student));
    }

    @GetMapping("/{studentId}/alerts")
    public ResponseEntity<List<Alert>> getAlerts(@PathVariable UUID studentId) {
        Student student = studentService.getStudentById(studentId);
        return ResponseEntity.ok(alertRepository.findByStudentAndResolvedFalse(student));
    }
}
