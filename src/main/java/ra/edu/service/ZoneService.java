package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.repository.ZoneRepository;
import ra.edu.response.ZoneStatisticsResponse;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ZoneService {
    private final ZoneRepository zoneRepository;

    public List<ZoneStatisticsResponse> getZoneStatisticsV1() {
        long start =  System.currentTimeMillis();
        List<ZoneStatisticsResponse> zones = zoneRepository.findAll()
                .stream().map(zone -> new ZoneStatisticsResponse(
                        zone.getId(),
                        zone.getName(),
                        zone.getCapacity(),
                        zone.getOccupiedSpots(),
                        zone.getCapacity() - zone.getOccupiedSpots()
                ))
                .toList();
        long end = System.currentTimeMillis();
        System.out.println("Total time spent in zones with V1: " + (end - start) + " ms");
        return zones;
    }

    public List<ZoneStatisticsResponse> getZoneStatisticsV2() {
        long start =  System.currentTimeMillis();
        List<ZoneStatisticsResponse> zones = zoneRepository.getZoneStatisticsV2();
        long end = System.currentTimeMillis();
        System.out.println("Total time spent in zones with V2: " + (end - start) + " ms");
        return zones;
    }
}
