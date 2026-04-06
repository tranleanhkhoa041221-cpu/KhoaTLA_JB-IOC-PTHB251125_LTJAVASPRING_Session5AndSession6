package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.entity.ParkingTicket;
import ra.edu.entity.Vehicle;
import ra.edu.entity.Zone;
import ra.edu.repository.ParkingTicketRepository;
import ra.edu.repository.VehicleRepository;
import ra.edu.repository.ZoneRepository;
import ra.edu.response.PageResponse;
import ra.edu.response.TicketResponse;
import ra.edu.response.TicketSummaryResponse;
import ra.edu.response.request.TicketRequest;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ParkingTicketService {
    private final ParkingTicketRepository parkingTicketRepository;
    private final VehicleRepository vehicleRepository;
    private final ZoneRepository zoneRepository;
    @Transactional
    public TicketResponse checkIn(TicketRequest ticketRequest) {
        Vehicle vehicle = vehicleRepository.findById(ticketRequest.getVehicleId())
                .orElseThrow(() ->  new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicle not found: " + ticketRequest.getVehicleId()));
        Zone zone = zoneRepository.findById(ticketRequest.getZoneId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Zone not found: " + ticketRequest.getZoneId()));

        if (zone.getOccupiedSpots() >= zone.getCapacity()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Zone capacity exceeded");

        }

        parkingTicketRepository.findActiveTicket(vehicle.getId())
                .ifPresent(parkingTicket -> {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Vehicle is already parked: " + ticketRequest.getVehicleId());
                });
        ParkingTicket parkingTicket = new ParkingTicket();
        parkingTicket.setVehicle(vehicle);
        parkingTicket.setZone(zone);
        parkingTicket.setCheckInTime(LocalDateTime.now());
        zone.setOccupiedSpots(zone.getOccupiedSpots() + 1);
        parkingTicketRepository.save(parkingTicket);
        zoneRepository.save(zone);

        return new TicketResponse(
                parkingTicket.getId(),
                vehicle.getLicensePlate(),
                zone.getName(),
                parkingTicket.getCheckInTime(),
                null
        );
    }

    @Transactional
    public TicketResponse checkOut(Long vehicleId) {
        ParkingTicket parkingTicket = parkingTicketRepository.findActiveTicket(vehicleId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No active ticket found: " + vehicleId));
        parkingTicket.setCheckOutTime(LocalDateTime.now());

        Zone zone = parkingTicket.getZone();
        zone.setOccupiedSpots(zone.getOccupiedSpots() - 1);
        parkingTicketRepository.save(parkingTicket);
        zoneRepository.save(zone);
        return new TicketResponse(
                parkingTicket.getId(),
                parkingTicket.getVehicle().getLicensePlate(),
                zone.getName(),
                parkingTicket.getCheckInTime(),
                parkingTicket.getCheckOutTime()
        );

    }

    public List<TicketSummaryResponse> getTodayTicketSummary() {
        return parkingTicketRepository.getTodayTicketSummary();
    }

    public PageResponse<TicketResponse> getHistory(
            Long parkingTicketId,
            String licensePlate,
            LocalDateTime fromDate,
            LocalDateTime toDate,
            int page,
            int size
    ) {
        Pageable pageable = PageRequest.of(page, size);

        Page<TicketResponse> result = parkingTicketRepository.searchHistory(
                parkingTicketId,
                licensePlate,
                fromDate,
                toDate,
                pageable
        );

        return new PageResponse<>(
                result.getContent(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages(),
                result.hasNext(),
                result.hasPrevious(),
                result.isFirst(),
                result.isLast()
        );
    }

}
