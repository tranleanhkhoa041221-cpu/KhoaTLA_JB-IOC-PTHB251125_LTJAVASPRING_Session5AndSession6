package ra.edu.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ra.edu.model.CourseStatus;

import java.util.List;


@NoArgsConstructor
    @AllArgsConstructor
    @Getter
    @Setter
    public class CourseResponseV1 {
        private Long id;
        private String title;
        private CourseStatus status;
        //    private Long instructorId;
//    private String instructorName;
//    private String instructorEmail;
        private InstructorShortResponse instructor;
        private List<StudentShortResponse> students;



    }




