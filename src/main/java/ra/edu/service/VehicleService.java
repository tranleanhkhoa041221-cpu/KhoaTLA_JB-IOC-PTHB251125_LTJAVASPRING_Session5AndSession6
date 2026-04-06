package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import ra.edu.entity.Vehicle;
import ra.edu.model.VehicleType;
import ra.edu.repository.VehicleRepository;
import ra.edu.response.PageResponse;
import ra.edu.response.VehicleResponse;
import ra.edu.response.request.VehicleCreateRequest;

@Service
@RequiredArgsConstructor
public class VehicleService {
        private final VehicleRepository vehicleRepository;

        public PageResponse<VehicleResponse> getPagedVehicles(
                Integer page,
                Integer size,
                Long vehicleId,
                VehicleType vehicleType,
                String keyword,
                String idVehicleDir,
                String licensePlateDir,
                String colorDir,
                String typeDir
                ) {

            if (page == null || page < 0) page = 0;
            if (size == null || size <= 0) size = 10;



            Pageable pageable = PageRequest.of(page, size);

            Page<VehicleResponse> result =
                    vehicleRepository.findAllByKeywordAndSort(vehicleId,vehicleType,keyword,normalize(idVehicleDir),normalize(licensePlateDir),normalize(colorDir),normalize(typeDir), pageable);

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
    private String normalize(String dir) {
        return (dir == null || dir.isBlank()) ? null : dir.toLowerCase();
    }

        public Vehicle createVehicle(VehicleCreateRequest request) {
            Vehicle v = new Vehicle();
            v.setLicensePlate(request.getLicensePlate());
            v.setColor(request.getColor());
            v.setType(request.getType());
            return vehicleRepository.save(v);
        }
    }


