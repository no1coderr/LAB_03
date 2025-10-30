/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author Hoang Anh
 */
public class Manager {
    private static ArrayList<StudentUneti> dsSinhVien = new ArrayList<>();
    private static ArrayList<StudentMarkTotal> dsDiem = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int luaChon;
        do {
            System.out.println("\n--- MENU QUẢN LÝ SINH VIÊN UNETI ---");
            System.out.println("1. Nhập thông tin n sinh viên Uneti."); // [cite: 212]
            System.out.println("2. Nhập m điểm thi cho các sinh viên này."); // [cite: 213]
            System.out.println("3. Sắp xếp sinh viên theo tên và hiển thị."); // [cite: 214]
            System.out.println("4. Tìm thông tin điểm thi theo id của sinh viên."); // [cite: 215]
            System.out.println("5. Exit"); // [cite: 216]
            System.out.print("Mời bạn chọn chức năng (1-5): ");

            try {
                 luaChon = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                luaChon = 0;
            }

            switch (luaChon) {
                case 1:
                    nhapNhungSinhVien();
                    break;
                case 2:
                    nhapDiemThi();
                    break;
                case 3:
                    sapXepVaHienThiSV();
                    break;
                case 4:
                    timDiemTheoId();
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

    private static void nhapNhungSinhVien() {
        System.out.print("Nhập số lượng sinh viên (n): ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("Nhập thông tin sinh viên thứ " + (i + 1) + ":");
            StudentUneti sv = new StudentUneti();
            sv.input();
            dsSinhVien.add(sv);
        }
        System.out.println("Đã nhập " + n + " sinh viên.");
    }

    private static void nhapDiemThi() {
        if (dsSinhVien.isEmpty()) {
            System.out.println("Cần nhập danh sách sinh viên trước.");
            return;
        }
        
        System.out.print("Nhập số lượng điểm thi cần nhập (m): ");
        int m = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < m; i++) {
            System.out.println("Nhập điểm thi thứ " + (i + 1) + ":");
            StudentMarkTotal diem = new StudentMarkTotal();
            
            String stuId;
            boolean tonTai;
            do {
                System.out.print("Nhập mã sinh viên: ");
                stuId = sc.nextLine();
                tonTai = kiemTraTonTaiSV(stuId); // [cite: 219]
                if (!tonTai) {
                    System.out.println("Mã sinh viên không tồn tại. Vui lòng nhập lại.");
                }
            } while (!tonTai);
            
            diem.setStuId(stuId);
            diem.input(); // Nhập các thông tin còn lại của điểm
            dsDiem.add(diem);
        }
        System.out.println("Đã nhập " + m + " điểm thi.");
    }

    private static boolean kiemTraTonTaiSV(String stuId) {
        for (StudentUneti sv : dsSinhVien) {
            if (sv.getStuId().equalsIgnoreCase(stuId)) {
                return true;
            }
        }
        return false;
    }

    private static void sapXepVaHienThiSV() {
        if (dsSinhVien.isEmpty()) {
            System.out.println("Chưa có sinh viên nào.");
            return;
        }
        
       
        Collections.sort(dsSinhVien, new Comparator<StudentUneti>() {
            @Override
            public int compare(StudentUneti sv1, StudentUneti sv2) {
                return sv1.getStuName().compareTo(sv2.getStuName());
            }
        });
        
        System.out.println("--- Danh sách sinh viên (đã sắp xếp theo tên) ---");
        for (StudentUneti sv : dsSinhVien) {
            sv.display();
            System.out.println("--------------------");
        }
    }

    private static void timDiemTheoId() {
        if (dsDiem.isEmpty()) {
            System.out.println("Chưa có dữ liệu điểm.");
            return;
        }
        
        System.out.print("Nhập ID sinh viên cần tìm điểm: ");
        String idTim = sc.nextLine();
        
        boolean timThay = false;
        System.out.println("--- Kết quả điểm thi cho SV (ID: " + idTim + ") ---");
        for (StudentMarkTotal diem : dsDiem) {
            if (diem.getStuId().equalsIgnoreCase(idTim)) {
                diem.display();
                System.out.println("--------------------");
                timThay = true;
            }
        }
        
        if (!timThay) {
            System.out.println("Không tìm thấy điểm thi nào cho sinh viên này.");
        }
    }
}
