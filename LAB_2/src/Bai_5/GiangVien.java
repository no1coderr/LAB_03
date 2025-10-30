/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_5;
import java.util.Scanner;
/**
 *
 * @author Hoang Anh
 */
public abstract class GiangVien {
    // Các thuộc tính chung [cite: 347, 348, 349, 350, 351, 352]
    private String tenGiangVien;
    private String email;
    private String diachi;
    private String dienThoai;
    private float tongLuong;
    private int soGioGiang;

    // Constructors [cite: 353]
    public GiangVien() {
    }

    public GiangVien(String tenGiangVien, String email, String diachi, String dienThoai, float tongLuong, int soGioGiang) {
        this.tenGiangVien = tenGiangVien;
        this.email = email;
        this.diachi = diachi;
        this.dienThoai = dienThoai;
        this.tongLuong = tongLuong;
        this.soGioGiang = soGioGiang;
    }

    // Các phương thức get/set [cite: 353]
    public String getTenGiangVien() { return tenGiangVien; }
    public void setTenGiangVien(String tenGiangVien) { this.tenGiangVien = tenGiangVien; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getDiachi() { return diachi; }
    public void setDiachi(String diachi) { this.diachi = diachi; }
    public String getDienThoai() { return dienThoai; }
    public void setDienThoai(String dienThoai) { this.dienThoai = dienThoai; }
    public float getTongLuong() { return tongLuong; }
    public void setTongLuong(float tongLuong) { this.tongLuong = tongLuong; }
    public int getSoGioGiang() { return soGioGiang; }
    public void setSoGioGiang(int soGioGiang) { this.soGioGiang = soGioGiang; }


  
    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tên giảng viên: ");
        tenGiangVien = sc.nextLine();
        System.out.print("Nhập email: ");
        email = sc.nextLine();
        System.out.print("Nhập địa chỉ: ");
        diachi = sc.nextLine();
        System.out.print("Nhập điện thoại: ");
        dienThoai = sc.nextLine();
        System.out.print("Nhập số giờ giảng trong tháng: ");
        soGioGiang = Integer.parseInt(sc.nextLine());
    }

   
    public void display() {
        // [cite: 362]
        System.out.println("\tTên GV: " + tenGiangVien);
        System.out.println("\tEmail: " + email);
        System.out.println("\tĐịa chỉ: " + diachi);
        System.out.println("\tĐiện thoại: " + dienThoai);
        System.out.println("\tSố giờ giảng: " + soGioGiang);
    }
    
    // Các phương thức trừu tượng 
    public abstract GiangVien inputq(); 
    public abstract void displayq(); 
    public abstract void tinhluong(); 
}
