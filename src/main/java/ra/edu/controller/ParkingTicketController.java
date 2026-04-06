package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.response.ApiResponse;
import ra.edu.response.PageResponse;
import ra.edu.response.TicketResponse;
import ra.edu.response.request.TicketRequest;
import ra.edu.service.ParkingTicketService;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
public class ParkingTicketController {
    private final ParkingTicketService parkingTicketService;

    @PostMapping("/check-in")
    public ResponseEntity<?> checkIn(@RequestBody TicketRequest req) {
        try {
            return new ResponseEntity<>(
                    ApiResponse.ok("Check-in successful", parkingTicketService.checkIn(req)),
                    HttpStatus.CREATED
            );
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
        }
    }

    @PutMapping("/check-out/{vehicleId}")
    public ResponseEntity<?> checkOut(@PathVariable Long vehicleId) {
        try {
            return new ResponseEntity<>(
                    ApiResponse.ok("Check-out successful", parkingTicketService.checkOut(vehicleId)),
                    HttpStatus.OK
            );
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
        }
    }
    @GetMapping("/summary")
    public ResponseEntity<?> getTodaySummary() {
        try {
            return new ResponseEntity<>(
                    ApiResponse.ok(
                            "Ticket summary for today",
                            parkingTicketService.getTodayTicketSummary()
                    ),
                    HttpStatus.OK
            );
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(
                    ApiResponse.error(e.getReason()),
                    e.getStatusCode()
            );
        }
    }
    @GetMapping("/history")
    public ResponseEntity<?> getHistory(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long parkingTicketId,
            @RequestParam(required = false) String licensePlate,

            @RequestParam(required = false)
            @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm")
            LocalDateTime fromDate,

            @RequestParam(required = false)
            @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm")
            LocalDateTime toDate
    ) {
        try {
            PageResponse<TicketResponse> data =
                    parkingTicketService.getHistory(parkingTicketId,licensePlate, fromDate, toDate, page, size);

            return new ResponseEntity<>(
                    ApiResponse.ok("Ticket history fetched successfully", data),
                    HttpStatus.OK
            );

        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(
                    ApiResponse.error(e.getReason()),
                    e.getStatusCode()
            );
        }
    }
}
