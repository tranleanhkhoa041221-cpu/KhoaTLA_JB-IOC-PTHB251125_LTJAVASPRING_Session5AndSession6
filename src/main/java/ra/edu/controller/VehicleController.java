package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.entity.Vehicle;
import ra.edu.model.VehicleType;
import ra.edu.response.ApiResponse;
import ra.edu.response.PageResponse;
import ra.edu.response.VehicleResponse;
import ra.edu.response.request.VehicleCreateRequest;
import ra.edu.service.VehicleService;

@RestController
@RequestMapping("/api/v1/vehicles")
@RequiredArgsConstructor
public class VehicleController {
    private final VehicleService vehicleService;

    @PostMapping
    public ResponseEntity<?> createVehicle(@RequestBody VehicleCreateRequest request) {
        try {
            Vehicle v = vehicleService.createVehicle(request);
            return new ResponseEntity<>(
                    ApiResponse.ok("Created successfully", v),
                    HttpStatus.CREATED
            );
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(
                    ApiResponse.error(e.getReason()),
                    e.getStatusCode()
            );
        }
    }

    @GetMapping
    public ResponseEntity<?> getVehicles(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Long vehicleId,
            @RequestParam(required = false) VehicleType vehicleType,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String idVehicleDir,
            @RequestParam(required = false) String licensePlateDir,
            @RequestParam(required = false) String colorDir,
            @RequestParam(required = false) String typeDir

    ) {
        try {
            PageResponse<VehicleResponse> data =
                    vehicleService.getPagedVehicles(page, size,  vehicleId, vehicleType, keyword,idVehicleDir,licensePlateDir,colorDir,typeDir);

            return new ResponseEntity<>(
                    ApiResponse.ok("Fetched successfully", data),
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
