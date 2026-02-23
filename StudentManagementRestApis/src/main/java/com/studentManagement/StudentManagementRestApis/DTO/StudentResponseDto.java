package com.studentManagement.StudentManagementRestApis.DTO;

import lombok.Data;

@Data
public class StudentResponseDto {

    private Long id;
    private String First_name;
    private String Last_name;
    private String email;

    public StudentResponseDto(String email, String firstName, String lastName) {


    }

    public StudentResponseDto(Long id, String first_name, String last_name, String email) {
        this.id = id;
        First_name = first_name;
        Last_name = last_name;
        this.email = email;


    }
}
