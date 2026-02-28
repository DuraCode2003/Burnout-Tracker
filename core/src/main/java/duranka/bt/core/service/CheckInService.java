package duranka.bt.core.service;

import duranka.bt.core.dto.CheckInRequest;
import duranka.bt.core.entity.DailyCheckIn;
import duranka.bt.core.entity.Student;
import duranka.bt.core.repository.DailyCheckInRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class CheckInService {

    private final DailyCheckInRepository checkInRepository;
    private final StudentService studentService;
    private final RabbitTemplate rabbitTemplate;

    public static final String NLP_EXCHANGE = "burnout.nlp.exchange";
    public static final String NLP_ROUTING_KEY = "nlp.request.key";

    public CheckInService(DailyCheckInRepository checkInRepository,
            StudentService studentService,
            RabbitTemplate rabbitTemplate) {
        this.checkInRepository = checkInRepository;
        this.studentService = studentService;
        this.rabbitTemplate = rabbitTemplate;
    }

    @Transactional
    public DailyCheckIn submitCheckIn(UUID studentId, CheckInRequest request) {
        Student student = studentService.getStudentById(studentId);

        if (checkInRepository.existsByStudentAndDate(student, LocalDate.now())) {
            throw new IllegalStateException("User has already checked in today.");
        }

        DailyCheckIn checkIn = new DailyCheckIn(
                student,
                LocalDate.now(),
                request.energyLevel(),
                request.moodLevel(),
                request.hoursSlept(),
                request.workloadIntensity(),
                request.notes());

        DailyCheckIn savedCheckIn = checkInRepository.save(checkIn);

        // If there are notes, trigger NLP analysis asynchronously via RabbitMQ
        if (savedCheckIn.getNotes() != null && !savedCheckIn.getNotes().trim().isEmpty()) {
            Map<String, Object> message = new HashMap<>();
            message.put("checkInId", savedCheckIn.getId().toString());
            message.put("text", savedCheckIn.getNotes());

            rabbitTemplate.convertAndSend(NLP_EXCHANGE, NLP_ROUTING_KEY, message);
        }

        return savedCheckIn;
    }
}
