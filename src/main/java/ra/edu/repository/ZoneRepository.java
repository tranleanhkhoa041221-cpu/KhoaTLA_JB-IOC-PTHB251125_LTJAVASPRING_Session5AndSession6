package ra.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ra.edu.entity.Zone;
import ra.edu.response.ZoneStatisticsResponse;

import java.util.List;

public interface ZoneRepository extends JpaRepository<Zone, Long> {

    @Query("""
    SELECT new ra.edu.response.ZoneStatisticsResponse(z.id,z.name,z.capacity,z.occupiedSpots,(z.capacity - z.occupiedSpots))
    FROM Zone z
""")
    List<ZoneStatisticsResponse> getZoneStatisticsV2();
}
