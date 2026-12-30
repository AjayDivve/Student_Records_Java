package com.school.service;

import com.school.data.Records;
import com.school.entity.StudentAcademicEntity;
import com.school.entity.StudentDetailsEntity;

public class StudentRecordViewService {
    public void viewRecord(int stuRollNo){
        if(Records.studentDetails != null && Records.studentAcademicRecords != null){
            if(Records.studentDetails.containsKey(stuRollNo)){
                StudentDetailsEntity stuDetailsEnt = Records.studentDetails.get(stuRollNo);
                StudentAcademicEntity stuAcademicEnt = Records.studentAcademicRecords.get(stuRollNo);
                System.out.println("Details of the student\n"+
                                    "Student Roll Number: "+stuRollNo+
                                    "\nStudent Name: "+stuDetailsEnt.getStudentName()+
                                    "\nStudent Class Standard: "+stuDetailsEnt.getClassStandard()+
                                    "\nStudent Address: "+stuDetailsEnt.getStudentAddress()+
                                    "\nStudent Father Name: "+stuDetailsEnt.getFather()+
                                    "\nStudent Mother Name: "+stuDetailsEnt.getMother()+
                                    "\nStudent Contact Number:"+stuDetailsEnt.getContact()+
                                    "\n-----------------------------------------------------------\n"+
                                    "Academic Records of the Student\n"+
                                    "English Mark: "+stuAcademicEnt.getEnglishMark()+
                                    "\nMathematics Mark: "+stuAcademicEnt.getMathsMark()+
                                    "\nPhysics Mark: "+stuAcademicEnt.getMathsMark()+
                                    "\nChemistry Mark: "+stuAcademicEnt.getChemistryMark()+
                                    "\nComputer Science Mark: "+stuAcademicEnt.getComputerSceinceMark()
                );
            }else{
                System.out.println("This record does not exist");
            }
        }else{
            System.out.println("Recordds are empty");
        }
    }
}
