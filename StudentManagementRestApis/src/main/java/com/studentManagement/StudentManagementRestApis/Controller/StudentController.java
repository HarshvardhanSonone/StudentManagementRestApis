package com.studentManagement.StudentManagementRestApis.Controller;


import com.studentManagement.StudentManagementRestApis.DTO.StudentRequestDto;
import com.studentManagement.StudentManagementRestApis.DTO.StudentResponseDto;
import com.studentManagement.StudentManagementRestApis.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // 1. Create student
    @PostMapping
    public ResponseEntity<StudentResponseDto> addStudent(
        @Valid    @RequestBody StudentRequestDto studentRequestDto) {

        StudentResponseDto responseDto = service.addStudent(studentRequestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    // 2. Get all students
    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudents() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Student added successfully");

        return ResponseEntity.ok(service.getAllStudents());

    }

    // 3. Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStudentById(id));
    }

    // 4. Update student
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDto> updateStudent(
            @PathVariable Long id,
            @Valid
            @RequestBody StudentRequestDto requestDto) {

        Map<String, String> response = new HashMap<>();
        response.put("message", "Student Updated successfully");

        return ResponseEntity.ok(service.updateStudent(id, requestDto));
    }

    // 5. Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Student deleted successfully");

        return ResponseEntity.noContent().build();
    }
}
