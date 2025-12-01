package dev.springApp.controllers;

import dev.springApp.dto.Student;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;

import java.awt.*;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RequestMapping("api/base")
@RestController

public class baseController {

    private Long counter = 0L;

    private Long genId() {
        return counter++;
    }

    private final List<Student> students = new ArrayList<>();

        @PostConstruct
        private void init() {
         students.add(new Student(0L,"User1","IVT","+7"));
         students.add(new Student(1L,"User2","IST","+8"));
         students.add(new Student(2L,"User3","IVT","+9"));
        }

        @PostMapping(value = "students",  produces = APPLICATION_JSON_VALUE)
        public Student createStudent(@RequestBody Student newStudent) {
            return addStudent(newStudent);
        }
        private Student addStudent(Student student) {
            student.setId(genId());
            students.add(student);
            return student;
        }

        @PutMapping(value = "students",  produces = APPLICATION_JSON_VALUE)
        public Student changeStudent(@RequestBody Student changingStudent) {
            return updateStudent(changingStudent);
        }
        private Student updateStudent(Student student){
            if(student.getId() == null) {
                throw new RuntimeException("id cant be null");
            }
            Student changingStudent = students.stream()
                    .filter(el-> Objects.equals(el.getId(), student.getId()))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("student with id: " + student.getId() + "was not found"));

            changingStudent.setFio(student.getFio());
            changingStudent.setGroup(student.getGroup());
            changingStudent.setPhoneNumber(student.getPhoneNumber());
            return student;
        }

        @DeleteMapping(value = "students/{id}",  produces = APPLICATION_JSON_VALUE)
         public Long deleteStudent(@PathVariable("id") Long id) {
            return removeStudent(id);
        }
        private Long removeStudent(Long id) {
            students.removeIf(el->el.getId().equals(id));
            return id;
        }

    @GetMapping(value = "students/{id}", produces = APPLICATION_JSON_VALUE)
    public Student getStudentById(@PathVariable("id") Long id){
        return students.stream()
                .filter(el -> el.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("student id:" + id + "was not found"));
    }
//@GetMapping("getStudents")
//public List<Student> getStudents() {
//    return students;
//}

            @GetMapping("check")
                public String greetJava() {
                return "OK! " + new Date();
            }
}
