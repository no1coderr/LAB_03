/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_5;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Hoang Anh
 */
public class QuanLiGiaoVien {

    private static ArrayList<GiangVien> dsGV = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int luaChon;
        do {
            System.out.println("\n--- MENU QUẢN LÝ GIẢNG VIÊN ---");
            System.out.println("1. Nhập vào thông tin của giảng viên"); 
            System.out.println("2. Xuất danh sách toàn bộ giảng viên"); 
            System.out.println("3. Xuất danh sách giảng viên cơ hữu"); 
            System.out.println("4. Xuất danh sách giảng viên thỉnh giảng"); 
            System.out.println("5. Tính tổng số tiền lương của toàn bộ giảng viên"); 
            System.out.println("6. Tìm giảng viên có tổng lương cao nhất"); 
            System.out.println("7. Thoát");
            System.out.print("Mời bạn chọn chức năng (1-7): ");
            
            try {
                 luaChon = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                luaChon = 0;
            }

            switch (luaChon) {
                case 1:
                    nhapGiangVien();
                    break;
                case 2:
                    xuatDanhSach(null); 
                    break;
                case 3:
                    xuatDanhSach(GiangVienCoHuu.class); 
                    break;
                case 4:
                    xuatDanhSach(GiangVienThinhGiang.class); 
                    break;
                case 5:
                    tinhTongLuong();
                    break;
                case 6:
                    timLuongCaoNhat();
                    break;
                case 7:
                    System.out.println("Đã thoát chương trình.");
                    break;
                default:
                    System.out.println("Chức năng không hợp lệ. Vui lòng chọn lại.");
            }
        } while (luaChon != 7);
        sc.close();
    }

    private static void nhapGiangVien() {
        System.out.print("Bạn muốn nhập giảng viên (1: Cơ hữu, 2: Thỉnh giảng): ");
        int loai = Integer.parseInt(sc.nextLine());
        GiangVien gv;
        
        if (loai == 1) {
            gv = new GiangVienCoHuu();
        } else if (loai == 2) {
            gv = new GiangVienThinhGiang();
        } else {
            System.out.println("Loại không hợp lệ.");
            return;
        }
        
        gv.inputq();
        gv.tinhluong();
        dsGV.add(gv);
        System.out.println("Đã thêm giảng viên.");
    }

    private static void xuatDanhSach(Class<?> loaiGiangVien) {
        if (dsGV.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        
        String tieuDe = "--- Danh sách toàn bộ giảng viên ---";
        if (loaiGiangVien == GiangVienCoHuu.class) {
            tieuDe = "--- Danh sách giảng viên cơ hữu ---";
        } else if (loaiGiangVien == GiangVienThinhGiang.class) {
            tieuDe = "--- Danh sách giảng viên thỉnh giảng ---";
        }
        
        System.out.println(tieuDe);
        boolean timThay = false;
        for (GiangVien gv : dsGV) {
            if (loaiGiangVien == null || loaiGiangVien.isInstance(gv)) {
                gv.displayq(); 
                System.out.println("-------------------------");
                timThay = true;
            }
        }
        
        if (!timThay && loaiGiangVien != null) {
            System.out.println("Không có giảng viên thuộc loại này.");
        }
    }

    private static void tinhTongLuong() {
        if (dsGV.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        
        double tong = 0;
        for (GiangVien gv : dsGV) {
            tong += gv.getTongLuong();
        }
        System.out.printf("Tổng số tiền lương của toàn bộ giảng viên: %.0f\n", tong);
    }

    private static void timLuongCaoNhat() {
        if (dsGV.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        
        GiangVien maxLuongGV = dsGV.get(0);
        for (int i = 1; i < dsGV.size(); i++) {
            if (dsGV.get(i).getTongLuong() > maxLuongGV.getTongLuong()) {
                maxLuongGV = dsGV.get(i);
            }
        }
        
        System.out.println("--- Giảng viên có tổng lương cao nhất ---");
        maxLuongGV.displayq();
    }
}