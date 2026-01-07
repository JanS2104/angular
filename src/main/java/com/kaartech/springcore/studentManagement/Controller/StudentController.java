package com.kaartech.springcore.studentManagement.Controller;

import com.kaartech.springcore.studentManagement.Repository.StudentRepo;
import com.kaartech.springcore.studentManagement.entity.Student;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class StudentController {

    Logger logger = LoggerFactory.getLogger(StudentController.class);

    StudentRepo theStudentRepo;

    public StudentController(StudentRepo theStudentRepo){
        this.theStudentRepo = theStudentRepo;
    }

    @PostMapping("/students")
    public Student postStudent(@Valid @RequestBody Student student){
        student.setId(0);
        return theStudentRepo.save(student);
    }

    @GetMapping("/students")
    public List<Student> getStudents(){
        List<Student> studList = theStudentRepo.findAll();
        return studList;
    }


    @GetMapping("/students/{id}")
    public Optional<Student> getStudent(@PathVariable int id){
        Optional<Student> theStudent = theStudentRepo.findById(id);

        if(theStudent.isEmpty()){
            throw new StudentNotFoundException("Student Not Found : "+id);
        }
        return theStudent;

    }

    @PutMapping("/students/{id}")
    public ResponseEntity<Object> putStudent(@Valid @PathVariable int id, @RequestBody Student student){
        Optional<Student> dbStudent = theStudentRepo.findById(id);

        if(dbStudent.isEmpty()){
            throw new StudentNotFoundException("Student Not Found : "+id);
        }
        theStudentRepo.save(student);
        return ResponseEntity.ok(student);
    }


    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> putStudent(@PathVariable int id){
        Optional<Student> student = theStudentRepo.findById(id);

        if(student.isEmpty()){
            throw new StudentNotFoundException("Student Not Found : "+id);
        }
        theStudentRepo.deleteById(id);
        return ResponseEntity.ok("Deleted student object Successfully");
    }


   @GetMapping("/students/course/{course}")
    public List<Student> getStudentsByCourse(@PathVariable String course){
        List<Student> studList = theStudentRepo.findByCourse(course);
        return studList;

    }







}
