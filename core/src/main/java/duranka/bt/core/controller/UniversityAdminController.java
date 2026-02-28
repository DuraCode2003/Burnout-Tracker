package duranka.bt.core.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/university")
public class UniversityAdminController {

    // This is mocked for now.
    @GetMapping("/aggregate-heatmap")
    public ResponseEntity<Map<String, Object>> getAggregateHeatmap() {
        Map<String, Object> heatmapData = new HashMap<>();
        heatmapData.put("department", "Engineering");
        heatmapData.put("alertLevel", "HIGH");
        heatmapData.put("percentageOrangeZone", 65);

        return ResponseEntity.ok(heatmapData);
    }
}
