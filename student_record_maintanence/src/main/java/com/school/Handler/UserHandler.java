package com.school.Handler;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

import com.school.entity.StudentAcademicEntity;
import com.school.entity.StudentDetailsEntity;
import com.school.service.StudentRecordAddService;
import com.school.service.StudentRecordDeleteService;
import com.school.service.StudentRecordUpdateService;
import com.school.service.StudentRecordViewService;
import com.school.utilities.CommonUtility;

public class UserHandler {
    public void RecordsHandler(){
         byte option = 0;
        CommonUtility cu = new CommonUtility();
        HashMap<String,Object> entries;
        System.out.println("Student Records Management Portal"+
                           "\n-------------------------------\n"+
                           "Options To perform\n"+
                           "1 -> Add record\n2 -> Update Student Record\n3 -> Delete Student Record\n4 -> View Student Record\n"+
                           "Enter the Option(eg,1): ");
       Scanner sc = new Scanner(System.in);
       try{
         option = sc.nextByte();
       }catch(InputMismatchException e){
         System.out.println("Option MisMatched");
       }
       sc.close();
       entries = cu.getStudentDetailsFromUser(option);
       if(option == 1){
        StudentRecordAddService stuAddSer = new StudentRecordAddService();
        if(entries != null && entries.get("StudentDetails") != null && entries.get("StudentAcademic") != null){
            stuAddSer.addRecord((StudentDetailsEntity)entries.get("StudentDetails"), (StudentAcademicEntity)entries.get("StudentAcademic"));
        }else{
            System.out.println("user are trying to add Empty or mismatch records");
        }
       }
       else if(option == 2){
        StudentRecordUpdateService stuUpdateSer = new StudentRecordUpdateService();
        if(entries != null && entries.get("StudentDetails") != null && entries.get("StudentAcademic") != null){
            stuUpdateSer.UpdateRecords((StudentDetailsEntity)entries.get("StudentDetails"), (StudentAcademicEntity)entries.get("StudentAcademic"));
        }else{
            System.out.println("user trying to update records with empy or mismatch records");
        }
       }
       else if(option == 3){
        StudentRecordDeleteService stuDeleteSer = new StudentRecordDeleteService();
        if(entries != null && entries.get("StudentRollNo") != null){
            stuDeleteSer.deleteRecords((int)entries.get("StudentRollNo"));
        }else{
            System.out.println("user trying to delete the non existing record");
        }
       }
       else if(option == 4){
        StudentRecordViewService stuViewSer = new StudentRecordViewService();
        if(entries != null && entries.get("StudentRollNo") != null){
            stuViewSer.viewRecord((int)entries.get("StudentRollNo"));
        }else{
            System.out.println("user trying to view the non existing Record");
        }
       }
       else{
        System.out.println("Enter the Correct option");
       }
       this.RecordsHandler();
    }
}
