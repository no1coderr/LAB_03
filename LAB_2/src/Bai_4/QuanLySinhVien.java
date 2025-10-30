/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author Hoang Anh
 */
public class QuanLySinhVien {
    private static ArrayList<SinhVienPoly> dsSV = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int luaChon;
        do {
            System.out.println("\n--- MENU QUẢN LÝ SINH VIÊN POLY ---");
            System.out.println("1. Nhập danh sách sinh viên"); // [cite: 293]
            System.out.println("2. Xuất thông tin sinh viên"); // [cite: 294]
            System.out.println("3. Xuất danh sách sinh viên có học lực giỏi"); // [cite: 295]
            System.out.println("4. Sắp xếp danh sách sinh viên theo điểm"); // [cite: 296]
            System.out.println("5. Kết thúc");
            System.out.print("Mời bạn chọn chức năng (1-5): ");

            try {
                 luaChon = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                luaChon = 0;
            }

            switch (luaChon) {
                case 1:
                    nhapDanhSach();
                    break;
                case 2:
                    xuatDanhSach();
                    break;
                case 3:
                    xuatSVGioi();
                    break;
                case 4:
                    sapXepTheoDiem();
                    break;
                case 5:
                    System.out.println("Đã thoát chương trình.");
                    break;
                default:
                    System.out.println("Chức năng không hợp lệ. Vui lòng chọn lại.");
            }
        } while (luaChon != 5);
        sc.close();
    }

    private static void nhapDanhSach() {
        System.out.print("Bạn muốn nhập SV ngành nào? (1: IT, 2: Biz): ");
        int nganh = Integer.parseInt(sc.nextLine());
        
        System.out.print("Nhập họ tên: ");
        String hoTen = sc.nextLine();
        
        if (nganh == 1) { 
            System.out.print("Nhập điểm Java: ");
            double diemJava = Double.parseDouble(sc.nextLine());
            System.out.print("Nhập điểm CSS: ");
            double diemCss = Double.parseDouble(sc.nextLine());
            System.out.print("Nhập điểm HTML: ");
            double diemHtml = Double.parseDouble(sc.nextLine());
            dsSV.add(new SinhVienIT(hoTen, diemJava, diemCss, diemHtml));
        } else if (nganh == 2) { 
            System.out.print("Nhập điểm Marketing: ");
            double diemMarketing = Double.parseDouble(sc.nextLine());
            System.out.print("Nhập điểm Sales: ");
            double diemSales = Double.parseDouble(sc.nextLine());
            dsSV.add(new SinhVienBiz(hoTen, diemMarketing, diemSales));
        } else {
            System.out.println("Lựa chọn ngành không hợp lệ.");
        }
    }

    private static void xuatDanhSach() {
        if (dsSV.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        System.out.println("--- Danh sách sinh viên ---");
        for (SinhVienPoly sv : dsSV) {
            sv.xuat();
            System.out.println("-------------------------");
        }
    }

    private static void xuatSVGioi() {
        if (dsSV.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        System.out.println("--- Danh sách sinh viên học lực Giỏi ---");
        boolean timThay = false;
        for (SinhVienPoly sv : dsSV) {
            if (sv.getHocLuc().equalsIgnoreCase("Giỏi")) {
                sv.xuat();
                System.out.println("-------------------------");
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Không có sinh viên nào học lực Giỏi.");
        }
    }

    private static void sapXepTheoDiem() {
        if (dsSV.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        
        // Sắp xếp tăng dần theo điểm
        Collections.sort(dsSV, new Comparator<SinhVienPoly>() {
            @Override
            public int compare(SinhVienPoly sv1, SinhVienPoly sv2) {
                // Sử dụng Double.compare để so sánh
                return Double.compare(sv1.getDiem(), sv2.getDiem());
            }
        });
        
        System.out.println("Đã sắp xếp danh sách theo điểm tăng dần. Chọn 2 để xem kết quả.");
    }
}
