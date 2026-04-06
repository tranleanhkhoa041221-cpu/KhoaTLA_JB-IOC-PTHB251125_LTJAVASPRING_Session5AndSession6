package ra.edu.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ZoneStatisticsResponse {
    private Long id;
    private String name;
    private Integer capacity;
    private Integer occupiedSlots;
    private Integer availableSlots;
}
