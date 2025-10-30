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
public class GiangVienCoHuu extends GiangVien {
    private float luongThoaThuan; 
    private int soGioQuyDinh = 40; 

   
    public GiangVienCoHuu() {
        super();
    }
    
    
    @Override
    public GiangVien inputq() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập lương thỏa thuận: "); 
        this.luongThoaThuan = Float.parseFloat(sc.nextLine()); 
        return this; // [cite: 387]
    }

  
    public void displayq() {
        super.display(); 
        System.out.println("\tLương thỏa thuận: " + luongThoaThuan); 
        System.out.println("\tSố giờ quy định: " + soGioQuyDinh); 
        System.out.printf("\tTổng lương: %.0f\n", getTongLuong());
    }
    
    
    @Override
    public void tinhluong() {
        float luong;
        int soGioVuot = this.getSoGioGiang() - this.soGioQuyDinh;
        if (soGioVuot > 0) {
            // Lương = Lương thỏa thuận + (giờ vượt * 200000) [cite: 331, 396]
            luong = this.luongThoaThuan + (soGioVuot * 200000);
        } else {
            luong = this.luongThoaThuan;
        }
        this.setTongLuong(luong); 
    }
}