package ra.edu.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.model.CourseStatus;
import ra.edu.response.ApiResponse;
//import ra.edu.dto.CourseCreateRequest;
//import ra.edu.dto.CourseUpdateRequest;
import ra.edu.entity.Course;
import ra.edu.response.CourseResponse;
import ra.edu.response.CourseResponseV3;
import ra.edu.response.PageResponse;
import ra.edu.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

//    @GetMapping
//    public ResponseEntity<?> getAll(
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size,
//            @RequestParam(required = false) String sortBy,
//            @RequestParam(required = false) Sort.Direction direction,
//            @RequestParam(required = false) CourseStatus status,
//            @RequestParam(required = false) Long courseId,
//            @RequestParam(required = false) String keyword,
//            @RequestParam(required = false) String instructorFilter,
//            @RequestParam(required = false) String studentFilter
//
//    ) {
//        try {
//            return new ResponseEntity<>(
//                    ApiResponse.ok(
//                            "List of courses",
//                            courseService.searchAdvanced(
//                                    page, size, sortBy, direction,
//                                    status, courseId, keyword,instructorFilter,studentFilter)), HttpStatus.OK
//            );
//        } catch (ResponseStatusException e) {
//            return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
//        }
//    }
//    @GetMapping("/search")
//    public ResponseEntity<?> search(
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size,
//            @RequestParam(required = false) String sortBy,
//            @RequestParam(required = false) Sort.Direction direction,
//            @RequestParam(required = false) CourseStatus status,
//            @RequestParam(required = false) Long courseId,
//            @RequestParam(required = false) String keyword
//    ) {
//        try {
//            return new  ResponseEntity<>(
//                    ApiResponse.ok(
//                            "Search courses",
//                            courseService.search(page, size, sortBy, direction, status, courseId, keyword)
//                    ), HttpStatus.OK
//            );
//        } catch (ResponseStatusException e) {
//            return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
//        }
//    }
    @GetMapping("/findAll")
    public ResponseEntity<List<CourseResponseV3>> findAllV1(@RequestParam(required = false) String title,
                                                          @RequestParam(required = false) String status,
                                                          @RequestParam(required = false) String instructorName) {

        return new ResponseEntity<>(courseService.findAllV1(title,status,instructorName),HttpStatus.OK);


    }

    @GetMapping("/search")
    public ResponseEntity<?> search(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,

            @RequestParam(required = false) Long courseId,
            @RequestParam(required = false) CourseStatus status,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String instructorFilter,
            @RequestParam(required = false) Long instructorId,

            @RequestParam(required = false) String idDir,
            @RequestParam(required = false) String titleDir,
            @RequestParam(required = false) String statusDir,
            @RequestParam(required = false) String insIdDir,
            @RequestParam(required = false) String insNameDir,
            @RequestParam(required = false) String insEmailDir
    ) {
        try {
            return new ResponseEntity<>(
                    ApiResponse.ok(
                            "List of courses",
                            courseService.findAllV2(
                                    page, size,
                                    courseId, status, keyword, instructorFilter, instructorId,
                                    idDir, titleDir, statusDir, insIdDir, insNameDir, insEmailDir
                            )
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
    @GetMapping("/search-v2")
    public ResponseEntity<?> searchV2(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,

            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) Sort.Direction direction,

            @RequestParam(required = false) CourseStatus status,
            @RequestParam(required = false) Long courseId,
            @RequestParam(required = false) String keyword
    ) {
        try {
            return new ResponseEntity<>(
                    ApiResponse.ok(
                            "Search courses V2",
                            courseService.search(
                                    page,
                                    size,
                                    sortBy,
                                    direction,
                                    status,
                                    courseId,
                                    keyword
                            )
                    ), HttpStatus.OK
            );

        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(
                    ApiResponse.error(e.getReason()),
                    e.getStatusCode()
            );
        }
    }



}



