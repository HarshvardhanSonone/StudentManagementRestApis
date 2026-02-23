package com.studentManagement.StudentManagementRestApis.DTO;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@AllArgsConstructor
@Data // for setter getter and toString


public class StudentRequestDto {



    @NotBlank(message = "Name must not be blank")
    @JsonProperty("First_name")
    private String firstName;



    @NotBlank(message = "Last Name must not be blank")

    @JsonProperty("last_name")
    private String lastName;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email must not be blank")
    private String email;




}
