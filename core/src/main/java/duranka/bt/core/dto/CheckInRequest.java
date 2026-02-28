package duranka.bt.core.dto;

import duranka.bt.core.enums.WorkloadIntensity;
import jakarta.validation.constraints.*;

public record CheckInRequest(
        @NotNull @Min(1) @Max(10) Integer energyLevel,
        @NotNull @Min(1) @Max(10) Integer moodLevel,
        @NotNull @Min(0) Double hoursSlept,
        @NotNull WorkloadIntensity workloadIntensity,
        String notes) {
}
