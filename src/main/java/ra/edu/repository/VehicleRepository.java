package ra.edu.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ra.edu.entity.Vehicle;
import ra.edu.model.VehicleType;
import ra.edu.response.VehicleResponse;
@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {


    @Query("""
    SELECT new ra.edu.response.VehicleResponse(v.id,v.licensePlate,v.color,v.type)
    FROM Vehicle v
    WHERE (:vehicleId IS NULL OR v.id = :vehicleId)
    AND (CAST(:vehicleType AS string) IS NULL OR v.type = :vehicleType)
    AND (CAST(:keyword AS string) IS NULL OR v.licensePlate ILIKE CONCAT('%', CAST(:keyword AS string), '%') OR v.color ilike concat('%', cast(:keyword as string), '%'))
    ORDER BY
            CASE WHEN :idVehicleDir = 'asc' THEN v.id END ASC,
            CASE WHEN :idVehicleDir = 'desc' THEN v.id END DESC,
    
            CASE WHEN :licensePlateDir = 'asc' THEN v.licensePlate END ASC,
            CASE WHEN :licensePlateDir = 'desc' THEN v.licensePlate END DESC,
    
            CASE WHEN :colorDir = 'asc' THEN v.color END ASC,
            CASE WHEN :colorDir = 'desc' THEN v.color END DESC,
    
            CASE WHEN :typeDir = 'asc' THEN v.type END ASC,
            CASE WHEN :typeDir = 'desc' THEN v.type END DESC
                       
    """)
    Page<VehicleResponse>findAllByKeywordAndSort(@Param("vehicleId") Long vehicleId,
                                 @Param("vehicleType") VehicleType vehicleType,
                                          @Param("keyword") String keyword,
                                          @Param("idVehicleDir") String idVehicleDir,
                                          @Param("licensePlateDir") String licensePlateDir,
                                          @Param("colorDir") String colorDir,
                                          @Param("typeDir") String typeDir,
                                          Pageable pageable);


}
