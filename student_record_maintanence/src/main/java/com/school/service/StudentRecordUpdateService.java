package com.school.service;

import com.school.data.Records;
import com.school.entity.StudentAcademicEntity;
import com.school.entity.StudentDetailsEntity;

public class StudentRecordUpdateService {
    public void UpdateRecords(StudentDetailsEntity stuDetailsEnt,StudentAcademicEntity stuAcademicEnt){
        if(Records.studentDetails != null && Records.studentAcademicRecords != null){
            if(stuDetailsEnt != null && stuAcademicEnt != null){
                int stuRollNo = stuDetailsEnt.getStudentRollNo();
                Records.studentDetails.replace(stuRollNo, stuDetailsEnt);
                Records.studentAcademicRecords.replace(stuRollNo, stuAcademicEnt);
            }else{
                System.out.println("you are trying to delete the record");
            }
        }else{
            System.out.println("Records are empty");
        }
    }
}
