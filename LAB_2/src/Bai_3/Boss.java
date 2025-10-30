/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_3;

/**
 *
 * @author Hoang Anh
 */
public class Boss extends Employee {
    private double weeklySalary;

    public Boss(String name, double weeklySalary) {
        super(name);
        this.weeklySalary = weeklySalary;
    }

    // Cài đặt phương thức earnings
    @Override
    public double earnings() {
        return weeklySalary; // Lương cố định 
    }

    @Override
    public String toString() {
        return "Boss [Tên: " + name + ", Lương: " + earnings() + "]";
    }
}

