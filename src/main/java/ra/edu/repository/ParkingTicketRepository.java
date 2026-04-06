package ra.edu.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ra.edu.entity.ParkingTicket;
import ra.edu.response.TicketResponse;
import ra.edu.response.TicketSummaryResponse;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public interface ParkingTicketRepository extends JpaRepository<ParkingTicket,Long> {

    @Query("""
    SELECT pt FROM ParkingTicket pt 
    WHERE :vehicleId = pt.vehicle.id AND pt.checkOutTime IS NULL 
    ORDER BY pt.checkInTime DESC 
""")
    Optional<ParkingTicket> findActiveTicket(Long vehicleId);


    @Query("""
    SELECT new ra.edu.response.TicketSummaryResponse(pt.id,pt.vehicle.licensePlate,pt.zone.name,pt.checkInTime,pt.checkOutTime)
    FROM ParkingTicket pt 
    WHERE function('date', pt.checkInTime) = CURRENT_DATE
     
""")
    List<TicketSummaryResponse> getTodayTicketSummary();




    @Query("""
    SELECT new ra.edu.response.TicketResponse(pt.id,pt.vehicle.licensePlate,pt.zone.name,pt.checkInTime,pt.checkOutTime)
    FROM ParkingTicket pt
    WHERE (:parkingTicketId IS NULL OR pt.id = :parkingTicketId)
    AND (CAST(:licensePlate AS string ) IS NULL OR pt.vehicle.licensePlate = cast(:licensePlate AS string ))
    AND (CAST(:fromDate AS timestamp) IS NULL OR pt.checkInTime >= :fromDate)
    AND (CAST(:toDate AS timestamp) IS NULL OR pt.checkInTime <= :toDate)
    ORDER BY pt.checkInTime DESC 
""")
    Page<TicketResponse> searchHistory(
            @Param("parkingTicketId") Long parkingTicketId,
            @Param("licensePlate") String licensePlate,
            @Param("fromDate") LocalDateTime fromDate,
            @Param("toDate") LocalDateTime toDate,
            Pageable pageable
    );


}
