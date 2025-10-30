/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_2;

/**
 *
 * @author Hoang Anh
 */
public class StudentMarkTotal extends StudentMark {
   
    private int totalExamSubject;
    private float everageMark;

   
    public StudentMarkTotal() {
        super();
    }

    public StudentMarkTotal(int totalExamSubject, float everageMark) {
        super();
        this.totalExamSubject = totalExamSubject;
        this.everageMark = everageMark;
    }

   
    public int getTotalExamSubject() {
        return totalExamSubject;
    }

    public void setTotalExamSubject(int totalExamSubject) {
        this.totalExamSubject = totalExamSubject;
    }

    public float getEverageMark() {
        return everageMark;
    }

    public void setEverageMark(float everageMark) {
        this.everageMark = everageMark;
    }
    
   
    public int getTotalExamSubject(StudentMarkTotal[] list) {
        if(list == null) return 0;
        return list.length; 
    }

  
    public void calculateEverageMark(StudentMarkTotal[] list) {
        if (list == null || list.length == 0) {
            this.everageMark = 0;
            return;
        }
        
        float tongDiem = 0;
        for (StudentMarkTotal smt : list) {
            tongDiem += smt.getMark();
        }
        this.everageMark = tongDiem / list.length;
    }
    
   
    @Override
    public void display() {
        super.display(); 
    }
}