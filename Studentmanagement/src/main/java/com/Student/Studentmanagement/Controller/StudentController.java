package com.Student.Studentmanagement.Controller;

import com.Student.Studentmanagement.EntityClass.Student;
import com.Student.Studentmanagement.Service.StudentService;
import org.apache.catalina.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService service;
    @PostMapping
    public Student addStudent(@RequestBody Student s)
    {
        return service.saveStudent(s);
    }
    @GetMapping
    public List<Student>getStudent()
    {
        return service.getAllStudents();
    }
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id)
    {
        return service.getStudentById(id);
    }
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id ,@RequestBody Student s)
    {
        return service.updateStudent(id, s);
    }
    @DeleteMapping ("/{id}")
    public String delete(@PathVariable Long id)
    {
        service.deleteStudent(id);
        return "student Deleted";
    }

    
}
