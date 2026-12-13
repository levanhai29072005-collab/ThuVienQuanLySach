package model;

import java.time.Year;
import java.util.Scanner;

public abstract class Sach implements IThanhtien {
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private double donGia;
    private int soLuong;
    private int loaiSach;

    // Thuộc tính bổ sung cho Tuần 9
    private String ngayNhap;
    private String nhaXuatBan;

    public Sach() {}

    // Constructor Tuần 7 & 8
    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong) {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        this.namXuatBan = chuanHoaNamXuatBan(namXuatBan);
        this.soLuong = chuanHoaSoLuong(soLuong);
    }

    // Constructor dùng cho lớp con kế thừa ở Tuần 9
    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia >= 0 ? donGia : 0;
        this.soLuong = chuanHoaSoLuong(soLuong);
        this.nhaXuatBan = nhaXuatBan;
    }

    private static int chuanHoaNamXuatBan(int namXuatBan) {
        int currentYear = Year.now().getValue();
        if (namXuatBan > 0 && namXuatBan <= currentYear) {
            return namXuatBan;
        }
        return currentYear;
    }

    private static int chuanHoaSoLuong(int soLuong) {
        return Math.max(0, soLuong);
    }

    /** Đọc số nguyên từ bàn phím và lặp lại nếu người dùng nhập sai định dạng. */
    public static int nhapSoNguyen(Scanner sc, String loiNhac) {
        while (true) {
            System.out.print(loiNhac);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Gia tri khong hop le! Vui long nhap so nguyen.");
            }
        }
    }

    /** Đọc số thực hữu hạn từ bàn phím và lặp lại nếu nhập sai định dạng. */
    public static double nhapSoThuc(Scanner sc, String loiNhac) {
        while (true) {
            System.out.print(loiNhac);
            String line = sc.nextLine().trim();
            try {
                double val = Double.parseDouble(line);
                if (Double.isFinite(val)) {
                    return val;
                }
            } catch (NumberFormatException ignored) {
                // Thông báo lỗi bên dưới và yêu cầu nhập lại
            }
            System.out.println("Gia tri khong hop le! Vui long nhap so hop le.");
        }
    }

    // --- Getters & Setters ---
    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }

    public String getTieuDe() { return tieuDe; }
    public void setTieuDe(String tieuDe) { this.tieuDe = tieuDe; }

    public String getTacGia() { return tacGia; }
    public void setTacGia(String tacGia) { this.tacGia = tacGia; }

    public int getNamXuatBan() { return namXuatBan; }
    public void setNamXuatBan(int namXuatBan) {
        this.namXuatBan = chuanHoaNamXuatBan(namXuatBan);
    }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) {
        if (donGia >= 0) {
            this.donGia = donGia;
        }
    }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) {
        this.soLuong = chuanHoaSoLuong(soLuong);
    }

    public int getLoaiSach() { return loaiSach; }
    public void setLoaiSach(int loaiSach) { this.loaiSach = loaiSach; }

    public String getNgayNhap() { return ngayNhap; }
    public void setNgayNhap(String ngayNhap) { this.ngayNhap = ngayNhap; }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) { this.nhaXuatBan = nhaXuatBan; }

    // --- Phương thức nhập/xuất cơ bản cho Tuần 9 (các lớp con sẽ kế thừa) ---
    public void nhapThongTinKeThua(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        setMaSach(sc.nextLine().trim());
        System.out.print("Nhap ngay nhap (dd/mm/yyyy): ");
        setNgayNhap(sc.nextLine().trim());
        setDonGia(nhapSoThuc(sc, "Nhap don gia: "));
        setSoLuong(nhapSoNguyen(sc, "Nhap so luong: "));
        System.out.print("Nhap nha xuat ban: ");
        setNhaXuatBan(sc.nextLine().trim());
    }

    public void hienThiThongTinKeThua() {
        System.out.print("Ma sach: " + maSach
                + " | Ngay nhap: " + ngayNhap
                + " | Don gia: " + String.format("%,.0f", donGia)
                + " | So luong: " + soLuong
                + " | NXB: " + nhaXuatBan);
    }

    // --- Các phương thức từ Tuần 3 -> 8 (giữ nguyên để tương thích) ---
    public void nhapThongTin(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        setMaSach(sc.nextLine().trim());
        System.out.print("Nhap tieu de (ten sach): ");
        setTieuDe(sc.nextLine().trim());
        System.out.print("Nhap tac gia: ");
        setTacGia(sc.nextLine().trim());
        setNamXuatBan(nhapSoNguyen(sc, "Nhap nam xuat ban: "));
        setDonGia(nhapSoThuc(sc, "Nhap don gia: "));
        setSoLuong(nhapSoNguyen(sc, "Nhap so luong: "));

        System.out.println("--- Chon loai sach ---");
        System.out.println("1. Sach giao khoa");
        System.out.println("2. Sach tham khao");
        System.out.println("3. Sach chuyen nganh");
        System.out.println("4. Sach khac");
        setLoaiSach(nhapSoNguyen(sc, "Vui long nhap lua chon (1-4): "));
    }

    public void nhapThongTinCoBan(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        setMaSach(sc.nextLine().trim());
        System.out.print("Nhap tieu de sach: ");
        setTieuDe(sc.nextLine().trim());
        System.out.print("Nhap tac gia: ");
        setTacGia(sc.nextLine().trim());
        setNamXuatBan(nhapSoNguyen(sc, "Nhap nam xuat ban: "));
        setSoLuong(nhapSoNguyen(sc, "Nhap so luong: "));
    }

    public void hienThiThongTin() {
        System.out.println("\n----- THONG TIN SACH -----");
        System.out.println("Ma sach: " + getMaSach());
        System.out.println("Tieu de: " + getTieuDe());
        System.out.println("Tac gia: " + getTacGia());
        System.out.println("Nam xuat ban: " + getNamXuatBan());
        System.out.println("So luong: " + getSoLuong());
        if (donGia > 0) {
            System.out.println("Don gia: " + getDonGia());
            System.out.println("Loai sach: " + layTenLoaiSach());
        }
    }

    public abstract double tinhThanhTien();

    public double tinhPhiVanChuyen() {
        return tinhThanhTien() * 0.05;
    }

    public double tinhTongTienNhap() {
        return tinhThanhTien() + tinhPhiVanChuyen();
    }

    public boolean kiemTraHopLe() {
        int currentYear = Year.now().getValue();
        return this.donGia > 0 && this.soLuong >= 0 && this.namXuatBan > 0 && this.namXuatBan <= currentYear;
    }

    public String phanLoaiGia() {
        if (this.donGia < 50000) return "Sach gia thap";
        if (this.donGia <= 100000) return "Sach gia trung binh";
        if (this.donGia <= 200000) return "Sach gia cao";
        return "Sach gia dac biet";
    }

    public String phanLoaiTonKho() {
        if (this.soLuong == 0) return "Het sach";
        if (this.soLuong <= 5) return "Sap het";
        if (this.soLuong <= 20) return "Con it";
        return "Con nhieu";
    }

    public String layTenLoaiSach() {
        return switch (this.loaiSach) {
            case 1 -> "Sach giao khoa";
            case 2 -> "Sach tham khao";
            case 3 -> "Sach chuyen nganh";
            case 4 -> "Sach khac";
            default -> "Loai sach khong hop le";
        };
    }
}