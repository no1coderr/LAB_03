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
public class GiangVienThinhGiang extends GiangVien {
    private String coQuanLamViec; 

    public GiangVienThinhGiang() {
        super();
    }

   
    @Override
    public GiangVien inputq() {
        super.input(); 
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập cơ quan làm việc: ");
        this.coQuanLamViec = sc.nextLine();
        return this;
    }

   
    @Override
    public void displayq() {
        super.display(); 
        System.out.println("\tCơ quan làm việc: " + coQuanLamViec);
        System.out.printf("\tTổng lương: %.0f\n", getTongLuong());
    }

  
    @Override
    public void tinhluong() {
    
        float luong = this.getSoGioGiang() * 200000;
        this.setTongLuong(luong);
    }
}