package com.studentManagement.StudentManagementRestApis.Service;

import com.studentManagement.StudentManagementRestApis.DTO.StudentRequestDto;
import com.studentManagement.StudentManagementRestApis.DTO.StudentResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentService {


StudentResponseDto addStudent(StudentRequestDto requestDto);

    // Used List interface here  from collections in order to get data in List format
List<StudentResponseDto> getAllStudents();
StudentResponseDto getStudentById(Long id);

StudentResponseDto updateStudent(Long id, StudentRequestDto requestDto);

    // GET ALL STUDENT
    List<StudentResponseDto> getAllStudent();

    void deleteStudent(Long id);

}
