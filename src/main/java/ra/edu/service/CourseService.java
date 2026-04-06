package ra.edu.service;


import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
//import ra.edu.dto.CourseCreateRequest;
//import ra.edu.dto.CourseUpdateRequest;
import ra.edu.entity.Course;
import ra.edu.entity.Instructor;
import ra.edu.model.CourseStatus;
import ra.edu.repository.CourseRepository;
import ra.edu.repository.InstructorRepository;
import ra.edu.response.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;


//    public PageResponse<CourseResponse> searchAdvanced(
//            int page,
//            int size,
//            String sortBy,
//            Sort.Direction direction,
//            CourseStatus status,
//            Long courseId,
//            String keyword,
//            String instructorFilter,
//            String studentFilter
//
//    ) {
//
//
//        Pageable pageable;
//
//        Sort sort = Sort.unsorted();
//
//        if (sortBy != null && !sortBy.isBlank()) {
//            Sort.Direction dir = (direction != null) ? direction : Sort.Direction.ASC;
//            sort = Sort.by(dir, sortBy);
//
//        }
//
//        pageable = PageRequest.of(page, size, sort);
//
//
//        Page<Course> pageData = courseRepository.searchAdvanced(
//                status, courseId, keyword, instructorFilter, studentFilter, pageable
//        );
//
//        List<CourseResponse> data = pageData.getContent().stream()
//                .map(this::mapToCourseResponse)
//                .toList();
//
//        return new PageResponse<>(
//                data,
//                pageData.getNumber(),
//                pageData.getSize(),
//                pageData.getTotalElements(),
//                pageData.getTotalPages(),
//                pageData.hasNext(),
//                pageData.hasPrevious(),
//                pageData.isFirst(),
//                pageData.isLast()
//        );
//    }

    public PageResponse<CourseResponseV2> search(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction,
            CourseStatus status,
            Long courseId,
            String keyword
    ) {

        Sort sort = Sort.unsorted();
        if (sortBy != null && !sortBy.isBlank()) {
            sort = Sort.by(direction != null ? direction : Sort.Direction.ASC, sortBy);
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<CourseResponseV2> pageData = courseRepository.search(
                status, courseId, keyword, pageable
        );

        return new PageResponse<>(
                pageData.getContent(),
                pageData.getNumber(),
                pageData.getSize(),
                pageData.getTotalElements(),
                pageData.getTotalPages(),
                pageData.hasNext(),
                pageData.hasPrevious(),
                pageData.isFirst(),
                pageData.isLast()
        );
    }


    private CourseResponse mapToCourseResponse(Course c) {

        InstructorShortResponse instructor = null;
        if (c.getInstructor() != null) {
            instructor = new InstructorShortResponse(
                    c.getInstructor().getId(),
                    c.getInstructor().getName(),
                    c.getInstructor().getEmail()
            );
        }

        List<StudentShortResponse> students = c.getEnrollments().stream()
                .map(e -> new StudentShortResponse(
                        e.getStudent().getId(),
                        e.getStudent().getName(),
                        e.getStudent().getEmail()
                ))
                .toList();

        return new CourseResponse(
                c.getId(),
                c.getTitle(),
                c.getStatus(),
                instructor
//                students
        );


    }

    public List<CourseResponseV3> findAllV1(String title, String status, String instructorName) {
        List<Sort.Order> orders = new ArrayList<>();
        if (title != null && !title.isBlank()) {
            if (title.equalsIgnoreCase("desc")) {
                orders.add(new Sort.Order(Sort.Direction.DESC, "title"));

            } else {
                orders.add(new Sort.Order(Sort.Direction.ASC, "title"));
            }


        }
        if (status != null && !status.isBlank()) {
            if (status.equalsIgnoreCase("desc")) {
                orders.add(new Sort.Order(Sort.Direction.DESC, "status"));

            } else {
                orders.add(new Sort.Order(Sort.Direction.ASC, "status"));
            }
        }

        if (instructorName != null && !instructorName.isBlank()) {
            if (instructorName.equalsIgnoreCase("desc")) {
                orders.add(new Sort.Order(Sort.Direction.DESC, "instructor.name"));
            } else {
                orders.add(new Sort.Order(Sort.Direction.ASC, "instructor.name"));
            }
        }

        Sort sort = Sort.by(orders);
        Pageable pageable = PageRequest.of(0, 10, sort);
        Page<CourseResponseV3> page = courseRepository.findAllAndSort(pageable);

        return page.getContent();


    }

    public PageResponse<CourseResponse> findAllV2(
            int page,
            int size,

            Long courseId,
            CourseStatus status,
            String keyword,
            String instructorFilter,
            Long instructorId,

            String idDir,
            String titleDir,
            String statusDir,
            String insIdDir,
            String insNameDir,
            String insEmailDir
    ) {

        Pageable pageable = PageRequest.of(page, size);

        Page<CourseResponse> pageData = courseRepository.searchAndSort(
                courseId,
                status,
                keyword,
                instructorFilter,
                instructorId,

                normalize(idDir),
                normalize(titleDir),
                normalize(statusDir),
                normalize(insIdDir),
                normalize(insNameDir),
                normalize(insEmailDir),

                pageable
        );

        return new PageResponse<>(
                pageData.getContent(),
                pageData.getNumber(),
                pageData.getSize(),
                pageData.getTotalElements(),
                pageData.getTotalPages(),
                pageData.hasNext(),
                pageData.hasPrevious(),
                pageData.isFirst(),
                pageData.isLast()
        );
    }

    private String normalize(String dir) {
        return (dir == null || dir.isBlank()) ? null : dir.toLowerCase();
    }


}


