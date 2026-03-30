package com.example.demo.controller;

import com.example.demo.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private List<Student> students = new ArrayList<>(List.of(
            new Student(1, "Alice", "alice@email.com", 20),
            new Student(2, "Bob",
                    "bob@email.com",
                    22),
            new Student(3, "Carol", "carol@email.com", 21)
    ));
    private int nextId = 4;

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        System.out.println("get all students calling...");
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id){
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student student) {
        student.setId(nextId++);
        students.add(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    // PUT /api/students/{id} — Update student (replace all fields)
    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable int id,
                                          @RequestBody Student updated) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(updated.getName());
                s.setEmail(updated.getEmail());
                s.setAge(updated.getAge());
                return ResponseEntity.ok(s);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /api/students/{id} — Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

}
