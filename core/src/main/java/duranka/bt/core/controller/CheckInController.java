package duranka.bt.core.controller;

import duranka.bt.core.dto.CheckInRequest;
import duranka.bt.core.entity.DailyCheckIn;
import duranka.bt.core.service.CheckInService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/check-ins")
public class CheckInController {

    private final CheckInService checkInService;

    public CheckInController(CheckInService checkInService) {
        this.checkInService = checkInService;
    }

    @PostMapping("/{studentId}")
    public ResponseEntity<DailyCheckIn> submitCheckIn(
            @PathVariable UUID studentId,
            @Valid @RequestBody CheckInRequest request) {

        // In a real app, studentId comes from the JWT SecurityContext, not the path.
        DailyCheckIn checkIn = checkInService.submitCheckIn(studentId, request);
        return ResponseEntity.ok(checkIn);
    }
}
