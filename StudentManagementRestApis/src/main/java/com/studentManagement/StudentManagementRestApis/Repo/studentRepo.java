package com.studentManagement.StudentManagementRestApis.Repo;

import com.studentManagement.StudentManagementRestApis.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface studentRepo extends JpaRepository<Student,Long> {



}
