package in.siddharth.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import in.siddharth.entity.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {

}