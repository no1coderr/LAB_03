/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_2;

import java.util.Scanner;

/**
 *
 * @author Hoang Anh
 */
public class StudentMark implements Imark {
    // Các thuộc tính [cite: 192, 193, 194, 195, 196]
    private String StuId;
    private String className;
    private String subjectName;
    private int semester;
    private float mark;

    // Constructors [cite: 197]
    public StudentMark() {
    }

    public StudentMark(String StuId, String className, String subjectName, int semester, float mark) {
        this.StuId = StuId;
        this.className = className;
        this.subjectName = subjectName;
        this.semester = semester;
        this.mark = mark;
    }

    // Phương thức set/get [cite: 198]
    public String getStuId() {
        return StuId;
    }

    public void setStuId(String StuId) {
        this.StuId = StuId;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public float getMark() {
        return mark;
    }

    public void setMark(float mark) {
        this.mark = mark;
    }

    // Ghi đè phương thức [cite: 199]
    @Override
    public void input() {
        Scanner sc = new Scanner(System.in);
        // ID sinh viên sẽ được nhập từ lớp Manager
        System.out.print("Nhập tên lớp: ");
        className = sc.nextLine();
        System.out.print("Nhập tên môn học: ");
        subjectName = sc.nextLine();
        System.out.print("Nhập học kỳ: ");
        semester = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập điểm thi: ");
        mark = Float.parseFloat(sc.nextLine());
    }

    @Override
    public void display() {
        System.out.println("\tMã SV: " + StuId);
        System.out.println("\tLớp: " + className);
        System.out.println("\tTên môn học: " + subjectName);
        System.out.println("\tHọc kỳ: " + semester);
        System.out.println("\tĐiểm: " + mark);
    }
}
