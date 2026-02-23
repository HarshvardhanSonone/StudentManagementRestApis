package com.studentManagement.StudentManagementRestApis.Execption;

public class StudentNotFoundException  extends  RuntimeException{ // for all the exception related cases


    public StudentNotFoundException(String msg){
        super(msg);
    }
}
