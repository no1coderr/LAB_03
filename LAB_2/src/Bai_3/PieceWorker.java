/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_3;

/**
 *
 * @author Hoang Anh
 */
public class PieceWorker extends Employee {
    private int quantity;
    private final double wagePerPiece = 0.5; 

    public PieceWorker(String name, int quantity) {
        super(name);
        this.quantity = quantity;
    }

   
    @Override
    public double earnings() {
        return quantity * wagePerPiece; 
    }
    
     
    @Override
    public String toString() {
        return "PieceWorker [Tên: " + name + ", Số sản phẩm: " + quantity + ", Lương: " + earnings() + "]";
    }
}
