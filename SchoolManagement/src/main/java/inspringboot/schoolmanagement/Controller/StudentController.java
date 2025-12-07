package inspringboot.schoolmanagement.Controller;

import inspringboot.schoolmanagement.ApiResponse.ApiResponse;
import inspringboot.schoolmanagement.Model.Student;
import inspringboot.schoolmanagement.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/student")
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getStudents() {
        return ResponseEntity.status(200).body(studentService.getStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student) {
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("student added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Integer id,
                                                     @RequestBody @Valid Student student) {
        studentService.updateStudent(id, student);
        return ResponseEntity.status(200).body(new ApiResponse("student updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Integer id) {
        studentService.deleteStudent(id);
        return ResponseEntity.status(200).body(new ApiResponse("student deleted"));
    }

    @PutMapping("/assign/{studentId}/{courseId}")
    public ResponseEntity<?> assignCourse(@PathVariable Integer studentId,
                                                    @PathVariable Integer courseId) {
        studentService.assignCourse(studentId, courseId);
        return ResponseEntity.status(200).body(new ApiResponse("course assigned to student"));
    }

    @PutMapping("/change-major/{studentId}")
    public ResponseEntity<?> changeMajor(@PathVariable Integer studentId, @RequestBody String major) {
        studentService.changeMajor(studentId, major);
        return ResponseEntity.status(200).body(new ApiResponse("major changed and courses dropped"));
    }

}
