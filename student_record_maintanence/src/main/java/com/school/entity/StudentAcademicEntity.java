package com.school.entity;

public class StudentAcademicEntity {
    private int englishMark;
    private int mathsMark;
    private int physicsMark;
    private int chemistryMark;
    private int computerScienceMark;

    //getters method
    public int getEnglishMark(){
        return this.englishMark;
    }
    public int getMathsMark(){
        return this.mathsMark;
    }
    public int getPhysicsMark(){
        return this.physicsMark;
    }
    public int getChemistryMark(){
        return this.chemistryMark;
    }
    public int getComputerSceinceMark(){
        return this.computerScienceMark;
    }
    //setters method
    public void setEnglishMark(int englishMark){
        this.englishMark = englishMark;
    }
    public void setMathsMark(int mathsMark){
        this.mathsMark = mathsMark;
    }
    public void setPhysicsMark(int physicsMark){
        this.physicsMark = physicsMark;
    }
    public void setChemistryMark(int chemistryMark){
        this.chemistryMark = chemistryMark;
    }
    public void setComputerScienceMark(int computerScienceMark){
        this.computerScienceMark = computerScienceMark;
    }
   
}
