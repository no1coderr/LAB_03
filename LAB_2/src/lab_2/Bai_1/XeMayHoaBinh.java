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

    public class XeMayHoaBinh extends XeMay {
    private int n; 
    private XeMay[] mangxe; 

   
    public XeMayHoaBinh() {
        super();
    }

    
    @Override
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng xe máy tại Hòa Bình: ");
        n = Integer.parseInt(sc.nextLine());
        mangxe = new XeMay[n];
        System.out.println("Nhập thông tin cho " + n + " xe:");
        for (int i = 0; i < n; i++) {
            System.out.println("Nhập thông tin xe thứ " + (i + 1) + ":");
            mangxe[i] = new XeMay(); 
            mangxe[i].nhap(); 
        }
    }

    
    @Override
    public void hienthi() {
        System.out.println("--- Danh sách xe máy tại Hòa Bình ---");
        if (n == 0 || mangxe == null) {
            System.out.println("Chưa có dữ liệu.");
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.println("Thông tin xe máy thứ: " + (i + 1));
            mangxe[i].hienthi();
        }
    }

    
    public void sapXep() {
        if (n == 0 || mangxe == null) {
            System.out.println("Chưa có dữ liệu để sắp xếp.");
            return;
        }
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (mangxe[i].getBienso().compareTo(mangxe[j].getBienso()) > 0) {
                    XeMay temp = mangxe[i];
                    mangxe[i] = mangxe[j];
                    mangxe[j] = temp;
                }
            }
        }
        System.out.println("Đã sắp xếp danh sách xe tại Hòa Bình theo biển số.");
    }

   
    public void timKiem(String bienSoTim) {
        if (n == 0 || mangxe == null) {
            System.out.println("Chưa có dữ liệu để tìm kiếm.");
            return;
        }
        boolean timThay = false;
        for (int i = 0; i < n; i++) {
            if (mangxe[i].getBienso().equalsIgnoreCase(bienSoTim)) {
                System.out.println("Tìm thấy xe tại Hòa Bình:");
                mangxe[i].hienthi();
                timThay = true;
                break;
            }
        }
        if (!timThay) {
            System.out.println("Không tìm thấy xe có biển số " + bienSoTim + " tại Hòa Bình.");
        }
    }

   
    public void thongKe() {
        if (mangxe == null) {
            System.out.println("Số lượng xe đang quản lý tại Hòa Bình: 0");
        } else {
            System.out.println("Số lượng xe đang quản lý tại Hòa Bình: " + n);
        }
    }
}
