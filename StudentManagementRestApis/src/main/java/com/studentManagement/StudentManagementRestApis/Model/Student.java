package com.studentManagement.StudentManagementRestApis.Model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(
        name = "students",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "email")
        }
)

@Getter
@Setter
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private  String First_Name;

    @Column(nullable = false)
private  String Last_Name;

    @Column(nullable = false, unique = true)
    private  String email;

    public Student(){


    }

    public Student(long id, String first_Name, String last_Name, String email) {
        this.id = id;
        First_Name = first_Name;
        Last_Name = last_Name;
        this.email = email;
    }
}
