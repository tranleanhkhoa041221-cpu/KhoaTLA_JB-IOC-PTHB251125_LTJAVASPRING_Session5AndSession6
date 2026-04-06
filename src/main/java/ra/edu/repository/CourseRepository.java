package ra.edu.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ra.edu.entity.Course;
import ra.edu.model.CourseStatus;
import ra.edu.response.CourseResponse;
import ra.edu.response.CourseResponseV1;
import ra.edu.response.CourseResponseV2;
import ra.edu.response.CourseResponseV3;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
//    @Query("""
//        SELECT DISTINCT c FROM Course c
//        LEFT JOIN c.instructor i
//        LEFT JOIN c.enrollments e
//        LEFT JOIN e.student s
//        WHERE (:status IS NULL OR c.status = :status)
//        AND (:keyword IS NULL OR (
//                 LOWER(c.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
//            ))
//        AND (:instructorFilter IS NULL OR (
//                 LOWER(i.name) LIKE LOWER(CONCAT('%', :instructorFilter, '%'))
//                OR LOWER(i.email) LIKE LOWER(CONCAT('%', :instructorFilter, '%'))
//            ))
//        AND (:studentFilter IS NULL OR (
//                LOWER(s.name) LIKE LOWER(CONCAT('%', :studentFilter, '%'))
//                OR LOWER(s.email) LIKE LOWER(CONCAT('%', :studentFilter, '%'))
//
//            ))
//        order by
//        """)
//    @Query("SELECT c FROM Course c " +
//            "LEFT JOIN c.instructor i " +
//            "LEFT JOIN c.enrollments e " +
//            "LEFT JOIN  e.student s " +
//        "WHERE (:courseId IS null or c.id = :courseId) AND " +
//        "(cast(:status as string) IS NULL OR c.status = :status) AND " +
//        "(cast(:keyword as string) IS NULL  OR c.title ilike concat('%', cast(:keyword as string), '%')) AND " +
//        "(cast(:instructorFilter as string) IS NULL OR " +
//        "    (i.name ilike concat('%', cast(:instructorFilter as string), '%') OR " +
//        "     i.email ilike concat('%', cast(:instructorFilter as string), '%'))) AND " +
//        "(cast(:studentFilter as string) IS NULL OR " +
//        "   (s.name ilike concat('%', cast(:studentFilter as string), '%') OR " +
//        "    s.email ilike concat('%', cast(:studentFilter as string), '%')))" +
//            "order by (:idDirSort IS NULL OR concat(:idDirSort, ' ',:idDirSortDirection) )  ")
//
//    Page<Course> searchAdvanced(
//            @Param("status") CourseStatus status,
//            @Param("courseId") Long courseId,
//            @Param("keyword") String keyword,
//            @Param("instructorFilter") String instructorFilter,
//            @Param("studentFilter") String studentFilter,
//            @Param("idDirSort") String idDirSort,
//            @Param("titleDirSort") String titleDirSort,
//            @Param("statusDirSort") String statusDirSort,
//            @Param("insIdDirSort") String insIdDirSort,
//            @Param("insNameDirSort") String insNameDirSort,
//            @Param("insEmailDirSort") String insEmailDirSort,
//            @Param("idDirSortDirection") String idDirSortDirection,
//            @Param("titleDirSortDirection") String titleDirSortDirection,
//            @Param("statusDirSortDirection") String statusDirSortDirection,
//            @Param("insIdDirSortDirection") String insIdDirSortDirection,
//            @Param("insNameDirSortDirection") String insNameDirSortDirection,
//            @Param("insEmailDirSortDirection") String insEmailDirSortDirection,
//            Pageable pageable
//    );

    @Query("SELECT new ra.edu.response.CourseResponseV2(c.id,c.title,c.status) FROM Course c" +
            " WHERE (:courseId IS null or c.id = :courseId) AND " +
            "(cast(:status as string) IS NULL OR c.status = :status) AND " +
            "(cast(:keyword as string) IS NULL  OR c.title ilike concat('%', cast(:keyword as string), '%'))")

    Page<CourseResponseV2> search(
            @Param("status") CourseStatus status,
            @Param("courseId") Long courseId,
            @Param("keyword") String keyword,
            Pageable pageable
    );
    @Query("SELECT new ra.edu.response.CourseResponseV3(c.id,c.title,c.status,c.instructor.name) FROM Course c " )
    Page<CourseResponseV3> findAllAndSort(Pageable pageable);

    @Query("""
    SELECT new ra.edu.response.CourseResponse(
        c.id,
        c.title,
        c.status,
        new ra.edu.response.InstructorShortResponse(
            i.id,
            i.name,
            i.email
        )
    )
    FROM Course c
    LEFT JOIN c.instructor i
    WHERE
        (:courseId IS NULL OR c.id = :courseId)
        AND (CAST(:status AS string) IS NULL OR c.status = :status)
        AND (CAST(:keyword AS string) IS NULL OR c.title ILIKE CONCAT('%', CAST(:keyword AS string), '%'))
        AND (CAST(:instructorFilter AS string) IS NULL OR i.name ILIKE CONCAT('%', CAST(:instructorFilter AS string), '%') OR i.email ilike concat('%', cast(:instructorFilter as string), '%'))
        AND (:instructorId IS NULL OR i.id = :instructorId)
    ORDER BY
        CASE WHEN :idDir = 'asc' THEN c.id END ASC,
        CASE WHEN :idDir = 'desc' THEN c.id END DESC,

        CASE WHEN :titleDir = 'asc' THEN c.title END ASC,
        CASE WHEN :titleDir = 'desc' THEN c.title END DESC,

        CASE WHEN :statusDir = 'asc' THEN c.status END ASC,
        CASE WHEN :statusDir = 'desc' THEN c.status END DESC,

        CASE WHEN :insIdDir = 'asc' THEN i.id END ASC,
        CASE WHEN :insIdDir = 'desc' THEN i.id END DESC,

        CASE WHEN :insNameDir = 'asc' THEN i.name END ASC,
        CASE WHEN :insNameDir = 'desc' THEN i.name END DESC,

        CASE WHEN :insEmailDir = 'asc' THEN i.email END ASC,
        CASE WHEN :insEmailDir = 'desc' THEN i.email END DESC
    """)
    Page<CourseResponse> searchAndSort(
            @Param("courseId") Long courseId,
            @Param("status") CourseStatus status,
            @Param("keyword") String keyword,
            @Param("instructorFilter") String instructorFilter,
            @Param("instructorId") Long instructorId,

            @Param("idDir") String idDir,
            @Param("titleDir") String titleDir,
            @Param("statusDir") String statusDir,
            @Param("insIdDir") String insIdDir,
            @Param("insNameDir") String insNameDir,
            @Param("insEmailDir") String insEmailDir,

            Pageable pageable
    );

//    @Query("""
//SELECT new ra.edu.response.CourseResponse(
//    c.id,
//    c.title,
//    c.status,
//    new ra.edu.response.InstructorShortResponse(i.id, i.name, i.email),
//    (
//        SELECT new ra.edu.response.StudentShortResponse(s.id, s.name, s.email)
//        FROM StudentEnrollment e2
//        JOIN e2.student s
//        WHERE e2.course.id = c.id
//          AND (
//                CAST(:studentFilter AS string) IS NULL
//                OR s.name ILIKE CONCAT('%', CAST(:studentFilter AS string), '%')
//                OR s.email ILIKE CONCAT('%', CAST(:studentFilter AS string), '%')
//              )
//    )
//)
//FROM Course c
//LEFT JOIN c.instructor i
//WHERE (:courseId IS NULL OR c.id = :courseId)
//  AND (CAST(:status AS string) IS NULL OR c.status = :status)
//  AND (CAST(:keyword AS string) IS NULL OR c.title ILIKE CONCAT('%', CAST(:keyword AS string), '%'))
//  AND (
//        CAST(:instructorFilter AS string) IS NULL
//        OR i.name ILIKE CONCAT('%', CAST(:instructorFilter AS string), '%')
//        OR i.email ILIKE CONCAT('%', CAST(:instructorFilter AS string), '%')
//      )
//ORDER BY c.id ASC
//""")
//    Page<CourseResponseV1> searchSt(
//            Long courseId,
//            CourseStatus status,
//            String keyword,
//            String instructorFilter,
//            String studentFilter,
//            Pageable pageable
//    );








}


