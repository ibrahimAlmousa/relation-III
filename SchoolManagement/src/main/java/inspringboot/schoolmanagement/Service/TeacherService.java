package inspringboot.schoolmanagement.Service;

import inspringboot.schoolmanagement.ApiResponse.ApiException;
import inspringboot.schoolmanagement.DTO.TeacherNameDTO;
import inspringboot.schoolmanagement.Model.Course;
import inspringboot.schoolmanagement.Model.Teacher;
import inspringboot.schoolmanagement.Repository.CourseRepository;
import inspringboot.schoolmanagement.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository ;
    public List<Teacher> getTeachers() {
        return teacherRepository.findAll();
    }


    public void addTeacher(Teacher teacher) {
        teacherRepository.save(teacher);
    }

    public void updateTeacher(Integer id, Teacher teacher) {
        Teacher oldTeacher = teacherRepository.findTeacherById(id);

        if (oldTeacher == null) {
            throw new ApiException("teacher not found");
        }

        oldTeacher.setName(teacher.getName());
        oldTeacher.setAge(teacher.getAge());
        oldTeacher.setEmail(teacher.getEmail());
        oldTeacher.setSalary(teacher.getSalary());

        teacherRepository.save(oldTeacher);
    }

    public void deleteTeacher(Integer id) {
        Teacher teacher = teacherRepository.findTeacherById(id);

        if (teacher == null) {
            throw new ApiException("teacher not found");
        }

        teacherRepository.delete(teacher);
    }

    public Teacher getTeacherDetails(Integer id) {
        Teacher teacher = teacherRepository.findTeacherById(id);
        if (teacher == null) {
            throw new ApiException("teacher not found");
        }
        return teacher;
    }

    public TeacherNameDTO getTeacherByCourse(Integer course_id) {
        Course course = courseRepository.findCourseById(course_id);

        if (course == null) {
            throw new ApiException("course not found");
        }

        return new TeacherNameDTO(course.getTeacher().getName());
    }

}
