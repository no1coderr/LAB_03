/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_3;

/**
 *
 * @author Hoang Anh
 */
public class CommissionWorker extends Employee  {
    private double baseSalary;
    private int quantity;
    private final double commissionPerPiece = 0.1; // 

    public CommissionWorker(String name, double baseSalary, int quantity) {
        super(name);
        this.baseSalary = baseSalary;
        this.quantity = quantity;
    }

    // Cài đặt phương thức earnings
    @Override
    public double earnings() {
        return baseSalary + (quantity * commissionPerPiece); // Lương cố định + hoa hồng 
    }
    
    @Override
    public String toString() {
        return "CommissionWorker [Tên: " + name + ", Lương CB: " + baseSalary + ", Số SP: " + quantity + ", Lương: " + earnings() + "]";
    }
}
