package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.response.ApiResponse;
import ra.edu.service.ZoneService;

@RestController
@RequestMapping("/api/v1/zones")
@RequiredArgsConstructor
public class ZoneController {
    private final ZoneService zoneService;
    @GetMapping("/stats")
    public ResponseEntity<?> getStatsV1() {
        return ResponseEntity.ok(
                ApiResponse.ok("Zone statistics (Service logic)", zoneService.getZoneStatisticsV1())
        );
    }

    @GetMapping("/stats/v2")
    public ResponseEntity<?> getStatsV2() {
        return ResponseEntity.ok(
                ApiResponse.ok("Zone statistics (JPQL optimized)", zoneService.getZoneStatisticsV2())
        );
    }

}
