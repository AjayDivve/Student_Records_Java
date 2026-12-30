package com.school.service;

import com.school.data.Records;
import com.school.entity.StudentAcademicEntity;
import com.school.entity.StudentDetailsEntity;

public class StudentRecordAddService {
     public void addRecord(StudentDetailsEntity stuDetailsEnt, StudentAcademicEntity stuAcademicEnt){
        if(stuDetailsEnt != null && stuAcademicEnt != null){
            int stuRollNo = stuDetailsEnt.getStudentRollNo();
            Records.studentDetails.put(stuRollNo, stuDetailsEnt);
            Records.studentAcademicRecords.put(stuRollNo,stuAcademicEnt);
        }else{
            System.out.println("entered records are empty");
        }
     }
}
