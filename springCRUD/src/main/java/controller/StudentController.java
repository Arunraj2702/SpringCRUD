package controller;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import model.StudentDetail;

@RestController
@RequestMapping("/students")
public class StudentController {

    private Map<Integer, StudentDetail> studentMap = new HashMap<>();

    // CREATE
    @PostMapping
    public String addStudent(@RequestBody StudentDetail request) {
        studentMap.put(request.getId(), request);
        return "Student Added Successfully..!!";
    }

    // READ ALL
    @GetMapping
    public Collection<StudentDetail> getAllStudents() {
        return studentMap.values();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public StudentDetail getStudentById(@PathVariable int id) {
        return studentMap.get(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id,
                                @RequestBody StudentDetail student) {
        studentMap.put(id, student);
        return "Student Updated Successfully..!!";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        studentMap.remove(id);
        return "Student Deleted Successfully..!!";
    }
}

