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
public class XeMay implements Ixe {
    // Các thuộc tính [cite: 83, 84, 85, 86]
    String bienso;
    String loaixe;
    String mauxe;
    float giatien;

    // Constructors [cite: 87]
    public XeMay() {
    }

    public XeMay(String bienso, String loaixe, String mauxe, float giatien) {
        this.bienso = bienso;
        this.loaixe = loaixe;
        this.mauxe = mauxe;
        this.giatien = giatien;
    }

    // Các phương thức get/set [cite: 87]
    public String getBienso() {
        return bienso;
    }

    public void setBienso(String bienso) {
        this.bienso = bienso;
    }

    public String getLoaixe() {
        return loaixe;
    }

    public void setLoaixe(String loaixe) {
        this.loaixe = loaixe;
    }

    public String getMauxe() {
        return mauxe;
    }

    public void setMauxe(String mauxe) {
        this.mauxe = mauxe;
    }

    public float getGiatien() {
        return giatien;
    }

    public void setGiatien(float giatien) {
        this.giatien = giatien;
    }


    @Override
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("NHAP BIEN SO : ");
        bienso = sc.nextLine();
        System.out.print("NHAP LOAI XE: ");
        loaixe = sc.nextLine();
        System.out.print("NHAP MAU XE: ");
        mauxe = sc.nextLine();
        System.out.print("NHAP GIA TIEN: ");
        giatien = Float.parseFloat(sc.nextLine());
    }

    @Override
    public void hienthi() {
        System.out.println("\tBIEN SO: " + bienso);
        System.out.println("\tLOAI XE: " + loaixe);
        System.out.println("\tMAU XE: " + mauxe);
        System.out.println("\tGIA TIEN: " + giatien);
    }
}