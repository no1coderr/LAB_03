/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_4;

/**
 *
 * @author Hoang Anh
 */
public class SinhVienBiz extends SinhVienPoly {
    protected double diemMarketing;
    protected double diemSales;

    public SinhVienBiz(String hoTen, double diemMarketing, double diemSales) {
        super(hoTen, "Biz"); // 
        this.diemMarketing = diemMarketing;
        this.diemSales = diemSales;
    }

    // Ghi đè phương thức getDiem() 
    @Override
    public double getDiem() {
        
        return (2 * diemMarketing + diemSales) / 3;
    }
}
