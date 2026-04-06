package ra.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.entity.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor, Integer> {
}
