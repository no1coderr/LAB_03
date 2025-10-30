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
public class StudentUneti implements Imark {
    // Các thuộc tính [cite: 184, 185, 186, 187]
    private String StuId;
    private String StuName;
    private String gender;
    private String birthday;
    private String nativePlace;

    // Constructors [cite: 187]
    public StudentUneti() {
    }

    public StudentUneti(String StuId, String StuName, String gender, String birthday, String nativePlace) {
        this.StuId = StuId;
        this.StuName = StuName;
        this.gender = gender;
        this.birthday = birthday;
        this.nativePlace = nativePlace;
    }

    // Phương thức set/get [cite: 189]
    public String getStuId() {
        return StuId;
    }

    public void setStuId(String StuId) {
        this.StuId = StuId;
    }

    public String getStuName() {
        return StuName;
    }

    public void setStuName(String StuName) {
        this.StuName = StuName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public String getNativePlace() {
        return nativePlace;
    }

    public void setNativePlace(String nativePlace) {
        this.nativePlace = nativePlace;
    }

    // Ghi đè phương thức [cite: 190]
    @Override
    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sinh viên: ");
        StuId = sc.nextLine();
        System.out.print("Nhập tên sinh viên: ");
        StuName = sc.nextLine();
        System.out.print("Nhập giới tính: ");
        gender = sc.nextLine();
        System.out.print("Nhập ngày sinh: ");
        birthday = sc.nextLine();
        System.out.print("Nhập nơi sinh: ");
        nativePlace = sc.nextLine();
    }

    @Override
    public void display() {
        System.out.println("\tMã SV: " + StuId);
        System.out.println("\tTên SV: " + StuName);
        System.out.println("\tGiới tính: " + gender);
        System.out.println("\tNgày sinh: " + birthday);
        System.out.println("\tNơi sinh: " + nativePlace);
    }
}