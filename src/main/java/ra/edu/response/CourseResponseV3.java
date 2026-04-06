package ra.edu.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ra.edu.model.CourseStatus;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CourseResponseV3 {
    private Long id;
    private String title;
    private CourseStatus status;
    private String instructorName;
}
