package com.school.utilities;

import java.util.HashMap;
import java.util.Scanner;
import com.school.entity.StudentAcademicEntity;
import com.school.entity.StudentDetailsEntity;

public class CommonUtility {
    public HashMap<String,Object> getStudentDetailsFromUser(byte option){
        HashMap<String,Object> entries = new HashMap<String,Object>();
        Scanner sc = new Scanner(System.in);
        if(option == 1 || option == 2){
            StudentAcademicEntity stuAcademic = new StudentAcademicEntity();
            StudentDetailsEntity stuDetails = new StudentDetailsEntity();
            System.out.println("Enter the Student details");
            System.out.println("Student Roll No: ");
            int stuRollNo = sc.nextInt();
            sc.nextLine();
            System.out.println("Student Name: ");
            String stuName = sc.nextLine();
            System.out.println("Student Class Standard: ");
            String stuClass = sc.nextLine();
            System.out.println("Student Address: ");
            String stuAddress = sc.nextLine();
            System.out.println("Student Father Name: ");
            String stuFather = sc.nextLine();
            System.out.println("Student Mother Name: ");
            String stuMother = sc.nextLine();
            System.out.println("Student contact No: ");
            int stuContact = sc.nextInt();
            System.out.println("Enter the Student Academic Details\nEnglish Mark: ");
            int eng = sc.nextInt();
            System.out.println("Mathematics Mark: ");
            int maths = sc.nextInt();
            System.out.println("Physics Mark: ");
            int physics = sc.nextInt();
            System.out.println("Chemistry Mark: ");
            int chemistry = sc.nextInt();
            System.out.println("Computer Science Mark: ");
            int computerScience = sc.nextInt();
            if(stuRollNo != 0 && stuName != null && stuClass != null && stuFather != null && stuMother != null && stuContact != 0 && stuAddress !=null){
                stuDetails.setStudentRollNo(stuRollNo);
                stuDetails.setStudentName(stuName);
                stuDetails.setClassStandard(stuClass);
                stuDetails.setContact(stuContact);
                stuDetails.setFather(stuFather);
                stuDetails.setMother(stuMother);
                stuDetails.setStudentAddress(stuAddress);
                stuAcademic.setEnglishMark(eng);
                stuAcademic.setMathsMark(maths);
                stuAcademic.setPhysicsMark(physics);
                stuAcademic.setChemistryMark(chemistry);
                stuAcademic.setComputerScienceMark(computerScience);
                entries.put("StudentDetails", stuDetails);
                entries.put("StudentAcademic",stuAcademic);
            }else{
                System.out.println("Entered details are empty, Please re Enter\n");
                this.getStudentDetailsFromUser((byte)1);
            }
        }
        else if(option == 2 || option == 3){
            System.out.println("Enter the Student Roll No: ");
            entries.put("StudentRollNo",sc.nextInt());
        }
        sc.close();
        return entries;
    }
}
