/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_2.Bai_1;

import java.util.Scanner;

/**
 *
 * @author Hoang Anh
 */
public class QuanLyChung {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        XeMayHoaBinh qlHB = new XeMayHoaBinh();
        XeMayHaNoi qlHN = new XeMayHaNoi();
        int luaChon;

        do {
            System.out.println("\n--- MENU QUẢN LÝ CHUNG ---");
            System.out.println("1. Nhập thông tin cho n xe máy tại tỉnh Hòa Bình."); // [cite: 99]
            System.out.println("2. Nhập thông tin cho n xe máy tại tỉnh Hà Nội."); // [cite: 100]
            System.out.println("3. Sắp xếp danh sách tăng theo biển số xe."); // [cite: 101]
            System.out.println("4. Tìm kiếm thông tin xe theo biển số xe."); // [cite: 102]
            System.out.println("5. Thống kê số lượng xe đang quản lý."); // [cite: 103]
            System.out.println("6. Thoát"); // [cite: 104]
            System.out.print("Mời bạn chọn chức năng (1-6): ");
            
            try {
                 luaChon = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                luaChon = 0; // Gán giá trị không hợp lệ để lặp lại
            }

            switch (luaChon) {
                case 1:
                    qlHB.nhap();
                    break;
                case 2:
                    qlHN.nhap();
                    break;
                case 3:
                    System.out.println("Bạn muốn sắp xếp danh sách ở tỉnh nào? (1: Hòa Bình, 2: Hà Nội)");
                    int chonTinhSapXep = Integer.parseInt(sc.nextLine());
                    if (chonTinhSapXep == 1) {
                        qlHB.sapXep();
                        qlHB.hienthi();
                    } else if (chonTinhSapXep == 2) {
                        qlHN.sapXep();
                        qlHN.hienthi();
                    } else {
                        System.out.println("Lựa chọn không hợp lệ.");
                    }
                    break;
                case 4:
                    System.out.println("Bạn muốn tìm kiếm ở tỉnh nào? (1: Hòa Bình, 2: Hà Nội)");
                    int chonTinhTimKiem = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập biển số cần tìm: ");
                    String bienSoTim = sc.nextLine();
                    if (chonTinhTimKiem == 1) {
                        qlHB.timKiem(bienSoTim);
                    } else if (chonTinhTimKiem == 2) {
                        qlHN.timKiem(bienSoTim);
                    } else {
                        System.out.println("Lựa chọn không hợp lệ.");
                    }
                    break;
                case 5:
                    System.out.println("Bạn muốn thống kê ở tỉnh nào? (1: Hòa Bình, 2: Hà Nội, 3: Cả hai)");
                    int chonTinhThongKe = Integer.parseInt(sc.nextLine());
                    if (chonTinhThongKe == 1) {
                        qlHB.thongKe();
                    } else if (chonTinhThongKe == 2) {
                        qlHN.thongKe();
                    } else if (chonTinhThongKe == 3) {
                         qlHB.thongKe();
                         qlHN.thongKe();
                    } else {
                        System.out.println("Lựa chọn không hợp lệ.");
                    }
                    break;
                case 6:
                    System.out.println("Đã thoát chương trình.");
                    break;
                default:
                    System.out.println("Chức năng không hợp lệ. Vui lòng chọn lại.");
            }
        } while (luaChon != 6);

        sc.close();
    }
}