package inspringboot.schoolmanagement.Service;

import inspringboot.schoolmanagement.ApiResponse.ApiException;
import inspringboot.schoolmanagement.Model.Course;
import inspringboot.schoolmanagement.Model.Teacher;
import inspringboot.schoolmanagement.Repository.CourseRepository;
import inspringboot.schoolmanagement.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public List<Course> getCourses() {
        return courseRepository.findAll();
    }

    public void addCourse(Course course) {
        courseRepository.save(course);
    }

    public void updateCourse(Integer id, Course course) {
        Course oldCourse = courseRepository.findCourseById(id);

        if (oldCourse == null) {
            throw new ApiException("course not found");
        }

        oldCourse.setName(course.getName());
        courseRepository.save(oldCourse);
    }

    public void deleteCourse(Integer id) {
        Course course = courseRepository.findCourseById(id);

        if (course == null) {
            throw new ApiException("course not found");
        }

        courseRepository.delete(course);
    }

    public void assignTeacher(Integer teacher_id, Integer course_id) {
        Teacher teacher = teacherRepository.findTeacherById(teacher_id);
        Course course = courseRepository.findCourseById(course_id);

        if (course == null) {
            throw new ApiException("course not found");
        }

        if (teacher == null) {
            throw new ApiException("teacher not found");
        }

        course.setTeacher(teacher);
        courseRepository.save(course);
    }

    public void removeTeacherFromCourse(Integer course_id) {
        Course course = courseRepository.findCourseById(course_id);

        if (course == null) {
            throw new ApiException("course not found");
        }

        course.setTeacher(null);
        courseRepository.save(course);
    }
}
