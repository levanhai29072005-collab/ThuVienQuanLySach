package model;

import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    @Override
    public void nhapThongTinKeThua(Scanner sc) {
        super.nhapThongTinKeThua(sc);
        System.out.print("Nhap thue: ");
        this.thue = Double.parseDouble(sc.nextLine());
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