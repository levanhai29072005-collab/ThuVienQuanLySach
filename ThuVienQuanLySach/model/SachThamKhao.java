package model;

import exception.DuLieuKhongHopLeException;
import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(
            String maSach,
            String ngayNhap,
            double donGia,
            int soLuong,
            String nhaXuatBan,
            double thue)
            throws DuLieuKhongHopLeException {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = kiemTraThue(thue);
    }

    public SachThamKhao(
            String maSach,
            String tenSach,
            String tacGia,
            int namXuatBan,
            String ngayNhap,
            double donGia,
            int soLuong,
            String nhaXuatBan,
            double thue)
            throws DuLieuKhongHopLeException {
        super(maSach, tenSach, tacGia, namXuatBan, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = kiemTraThue(thue);
    }

    public static double kiemTraThue(double thue) throws DuLieuKhongHopLeException {
        if (!Double.isFinite(thue) || thue < 0) {
            throw new DuLieuKhongHopLeException("Thue khong duoc am va phai la so hop le!");
        }
        return thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) throws DuLieuKhongHopLeException {
        this.thue = kiemTraThue(thue);
    }

    @Override
    public void kiemTraDuLieu() throws DuLieuKhongHopLeException {
        super.kiemTraDuLieu();
        setThue(this.thue);
    }

    @Override
    public void nhapThongTin() {
        nhapThongTin(SHARED_SCANNER);
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        nhapThongTinKeThua(sc);
    }

    @Override
    public void nhapThongTinKeThua(Scanner sc) {
        super.nhapThongTinKeThua(sc);
        nhapDenKhiHopLe(() -> setThue(nhapSoThuc(sc, "Nhap thue (>= 0): ")));
    }

    @Override
    public void hienThiThongTin() {
        System.out.println(this);
    }

    @Override
    public double tinhThanhTien() {
        return (getSoLuong() * getDonGia()) + thue;
    }

    @Override
    public String toFileString() {
        return "STK|" + toBaseFileFields() + "|" + dinhDangSoFile(thue);
    }

    @Override
    public String toString() {
        return String.format(
                "[Sach Tham Khao] %s | Thue: %,.0f VND | Thanh tien: %,.0f VND",
                super.toString(),
                thue,
                tinhThanhTien());
    }
}
