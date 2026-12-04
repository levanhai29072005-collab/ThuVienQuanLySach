package model;

import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoac "cu"

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public void nhapThongTinKeThua(Scanner sc) {
        super.nhapThongTinKeThua(sc);
        System.out.print("Nhap tinh trang (moi / cu): ");
        this.tinhTrang = sc.nextLine().trim();
    }

    @Override
    public double tinhThanhTien() {
        double thanhTienGoc = getSoLuong() * getDonGia();
        if (tinhTrang != null && tinhTrang.trim().equalsIgnoreCase("cu")) {
            return thanhTienGoc * 0.5;
        }
        return thanhTienGoc; // Mac dinh la sach moi (100%)
    }

    @Override
    public void hienThiThongTinKeThua() {
        System.out.print("[Sach Giao Khoa] ");
        super.hienThiThongTinKeThua();
        System.out.printf(" | Tinh trang: %s | Thanh tien: %,.0f VND\n", tinhTrang, tinhThanhTien());
    }
}