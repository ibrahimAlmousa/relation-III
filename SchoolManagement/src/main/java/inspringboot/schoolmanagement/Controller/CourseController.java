package inspringboot.schoolmanagement.Controller;

import inspringboot.schoolmanagement.ApiResponse.ApiResponse;
import inspringboot.schoolmanagement.Model.Course;
import inspringboot.schoolmanagement.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/course")
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?> getCourses() {
        return ResponseEntity.status(200).body(courseService.getCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody @Valid Course course) {
        courseService.addCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("course added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer id,
                                                    @RequestBody @Valid Course course) {
        courseService.updateCourse(id, course);
        return ResponseEntity.status(200).body(new ApiResponse("course updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer id) {
        courseService.deleteCourse(id);
        return ResponseEntity.status(200).body(new ApiResponse("course deleted"));
    }

    @PutMapping("/assign/{teacherId}/{courseId}")
    public ResponseEntity<?> assignTeacher(@PathVariable Integer teacherId,
                                                     @PathVariable Integer courseId) {
        courseService.assignTeacher(teacherId, courseId);
        return ResponseEntity.status(200).body(new ApiResponse("teacher assigned"));
    }

    @PutMapping("/remove-teacher/{courseId}")
    public ResponseEntity<?> removeTeacher(@PathVariable Integer courseId) {
        courseService.removeTeacherFromCourse(courseId);
        return ResponseEntity.status(200).body(new ApiResponse("teacher removed"));
    }
}
