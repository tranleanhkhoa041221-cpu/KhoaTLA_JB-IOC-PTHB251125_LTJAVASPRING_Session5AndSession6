package ra.edu.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "parking_tickets")
public class ParkingTicket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    @Column(name = "check_in_time")
    private LocalDateTime checkInTime;
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    @Column(name = "check_out_time")
    private LocalDateTime checkOutTime;
    @ManyToOne
    @JoinColumn(name = "zone_id")
    private Zone zone;
    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;
}
