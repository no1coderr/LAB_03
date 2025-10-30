/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_3;

/**
 *
 * @author Hoang Anh
 */
public class Test {
    public static void main(String[] args) {
        // Tạo các đối tượng
        Employee boss = new Boss("Nguyễn Văn Sếp", 5000.0);
        Employee pieceWorker = new PieceWorker("Trần Thị Thợ", 850);
        Employee commissionWorker = new CommissionWorker("Lê Văn Bán Hàng", 1000.0, 1500);

        // Hiển thị thông tin lương
        System.out.println(boss.toString());
        System.out.println(pieceWorker.toString());
        System.out.println(commissionWorker.toString());
    }
}
