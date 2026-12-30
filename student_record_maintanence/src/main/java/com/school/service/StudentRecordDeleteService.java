package com.school.service;

import com.school.data.Records;

public class StudentRecordDeleteService {
    public void deleteRecords(int studentRollNo){
        if(Records.studentDetails != null && Records.studentAcademicRecords != null){
            if(Records.studentDetails.containsKey(studentRollNo)){
                Records.studentDetails.remove(studentRollNo);
                Records.studentAcademicRecords.remove(studentRollNo);
            }
            else{
                System.out.println("This student details and records does not exist");
            }
        }else{
            System.out.println("Records are empty");
        }
    }
}
