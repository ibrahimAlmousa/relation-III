package inspringboot.schoolmanagement.Repository;

import inspringboot.schoolmanagement.Model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TeacherRepository extends JpaRepository<Teacher, Integer> {

    Teacher findTeacherById(Integer id);

}
