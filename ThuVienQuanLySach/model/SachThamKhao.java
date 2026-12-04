package model;

import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue >= 0 ? thue : 0;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue >= 0) {
            this.thue = thue;
        }
    }

    @Override
    public void nhapThongTinKeThua(Scanner sc) {
        super.nhapThongTinKeThua(sc);
        double thueNhap = nhapSoThuc(sc, "Nhap thue: ");
        while (thueNhap < 0) {
            System.out.println("Thue khong duoc am! Vui long nhap lai.");
            thueNhap = nhapSoThuc(sc, "Nhap thue: ");
        }
        setThue(thueNhap);
    }

    @Override
    public double tinhThanhTien() {
        return (getSoLuong() * getDonGia()) + thue;
    }

    @Override
    public void hienThiThongTinKeThua() {
        System.out.print("[Sach Tham Khao] ");
        super.hienThiThongTinKeThua();
        System.out.printf(" | Thue: %,.0f | Thanh tien: %,.0f VND\n", thue, tinhThanhTien());
    }
}