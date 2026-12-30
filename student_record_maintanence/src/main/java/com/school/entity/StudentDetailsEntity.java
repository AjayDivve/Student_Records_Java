package com.school.entity;

public class StudentDetailsEntity {
    private String studentName;
    private int studentRollNo;
    private String studentAddress;
    private String father;
    private String mother;
    private int contact;
    private String classStandard;

    //getters method
    public String getStudentName(){
        return this.studentName;
    }
    public int getStudentRollNo(){
        return this.studentRollNo;
    }
    public String getStudentAddress(){
        return this.studentAddress;
    }
    public String getFather(){
        return this.father;
    }
    public String getMother(){
        return this.mother;
    }
    public int getContact(){
        return this.contact;
    }
    public String getClassStandard(){
        return this.classStandard;
    }

    //setters method
    public void setStudentName(String studentName){
        this.studentName = studentName;
    }
    public void setStudentRollNo(int studentRollNo){
        this.studentRollNo = studentRollNo;
    }
    public void setStudentAddress(String studentAddress){
        this.studentAddress = studentAddress;
    }
    public void setFather(String father){
        this.father = father;
    }
    public void setMother(String mother){
        this.mother = mother;
    }
    public void setContact(int contact){
        this.contact = contact;
    }
    public void setClassStandard(String classStandard){
        this.classStandard = classStandard;
    }

}
