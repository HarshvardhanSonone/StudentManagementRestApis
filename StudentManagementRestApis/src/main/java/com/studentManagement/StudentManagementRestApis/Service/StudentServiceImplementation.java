package com.studentManagement.StudentManagementRestApis.Service;

import com.studentManagement.StudentManagementRestApis.DTO.StudentRequestDto;
import com.studentManagement.StudentManagementRestApis.DTO.StudentResponseDto;
import com.studentManagement.StudentManagementRestApis.Execption.StudentNotFoundException;
import com.studentManagement.StudentManagementRestApis.Model.Student;
import com.studentManagement.StudentManagementRestApis.Repo.studentRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImplementation implements StudentService {

    private final studentRepo studentRepo;

    public StudentServiceImplementation(studentRepo studentRepo) {
        this.studentRepo = studentRepo;

    }
    // CRUD METHODS

    // ADD
    @Override
    public StudentResponseDto addStudent(StudentRequestDto requestDto) {

        Student student = mapToEntity(requestDto);
        Student savedStudent = studentRepo.save(student);
        return mapToResponseDto(savedStudent);

    }

    @Override
    public List<StudentResponseDto> getAllStudents() {
        return studentRepo.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    // FIND BY ID
    @Override
    public StudentResponseDto getStudentById(Long id) {

        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found of id" + id));
        return mapToResponseDto(student);
    }

    // UPDATE
    @Override
    public StudentResponseDto updateStudent(Long id, StudentRequestDto requestDto) {

        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

        student.setFirst_Name(requestDto.getFirstName());
        student.setLast_Name(requestDto.getLastName());
        // student.setId(requestDto.getId());
        student.setEmail(requestDto.getEmail());

        Student updated = studentRepo.save(student);
        return mapToResponseDto(updated);
    }

    // GET ALL STUDENT
    @Override
    public List<StudentResponseDto> getAllStudent() {

        return studentRepo.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    // DELETE
    @Override
    public void deleteStudent(Long id) {

        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

        studentRepo.delete(student);

    }

    // ----------------------MAPPING METHODS-----------//

    private Student mapToEntity(StudentRequestDto requestDto) {

        Student student = new Student();
        student.setFirst_Name(requestDto.getFirstName());
        student.setLast_Name(requestDto.getLastName());
        student.setEmail(requestDto.getEmail());

        return student;
    }

    private StudentResponseDto mapToResponseDto(Student savedStudent) {

        return new StudentResponseDto(

                // savedStudent.getId(),
                savedStudent.getEmail(),
                savedStudent.getFirst_Name(),
                savedStudent.getLast_Name());
    }

}
