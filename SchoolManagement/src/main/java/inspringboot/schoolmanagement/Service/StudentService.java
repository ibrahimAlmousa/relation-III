package inspringboot.schoolmanagement.Service;

import inspringboot.schoolmanagement.ApiResponse.ApiException;
import inspringboot.schoolmanagement.Model.Course;
import inspringboot.schoolmanagement.Model.Student;
import inspringboot.schoolmanagement.Repository.CourseRepository;
import inspringboot.schoolmanagement.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    public void addStudent(Student student) {
        studentRepository.save(student);
    }

    public void updateStudent(Integer id, Student student) {
        Student oldStudent = studentRepository.findStudentById(id);

        if (oldStudent == null) {
            throw new ApiException("student not found");
        }

        oldStudent.setName(student.getName());
        oldStudent.setAge(student.getAge());
        oldStudent.setMajor(student.getMajor());

        studentRepository.save(oldStudent);
    }

    public void deleteStudent(Integer id) {
        Student student = studentRepository.findStudentById(id);

        if (student == null) {
            throw new ApiException("student not found");
        }

        studentRepository.delete(student);
    }

    public Student getStudentById(Integer id) {
        Student student = studentRepository.findStudentById(id);

        if (student == null) {
            throw new ApiException("student not found");
        }

        return student;
    }

    public void assignCourse(Integer studentId, Integer courseId) {
        Student student = studentRepository.findStudentById(studentId);
        Course course = courseRepository.findCourseById(courseId);

        if (student == null) {
            throw new ApiException("student not found");
        }

        if (course == null) {
            throw new ApiException("course not found");
        }

        student.getCourses().add(course);
        course.getStudents().add(student);

        studentRepository.save(student);
    }



    public void changeMajor(Integer studentId, String major) {
        Student student = studentRepository.findStudentById(studentId);

        if (student == null) {
            throw new ApiException("student not found");
        }

        for (Course c : student.getCourses()) {
            c.getStudents().remove(student);
        }

        student.getCourses().clear();
        student.setMajor(major);

        studentRepository.save(student);
    }

}
