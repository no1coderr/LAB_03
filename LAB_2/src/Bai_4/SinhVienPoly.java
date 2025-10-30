/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_4;

/**
 *
 * @author Hoang Anh
 */
public abstract class SinhVienPoly  {
    protected String hoTen;
    protected String nganh;

    public SinhVienPoly(String hoTen, String nganh) {
        this.hoTen = hoTen;
        this.nganh = nganh;
    }

  
    public abstract double getDiem();

   
    public String getHocLuc() {
        double diem = getDiem();
        if (diem < 5) return "Yếu"; 
        if (diem < 7) return "Trung Bình"; 
        if (diem < 8) return "Khá";
        return "Giỏi"; 
    }

  
    public void xuat() {
        System.out.println("Họ tên: " + hoTen);
        System.out.println("Ngành: " + nganh);
        System.out.printf("Điểm: %.2f\n", getDiem());
        System.out.println("Học lực: " + getHocLuc());
    }
}
