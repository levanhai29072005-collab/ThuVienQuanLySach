package model;

import exception.DuLieuKhongHopLeException;
import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import java.util.Scanner;

public abstract class Sach implements IThanhtien, ITinhTien {
    protected static final Scanner SHARED_SCANNER = new Scanner(System.in);
    private static final int NAM_XUAT_BAN_TOI_THIEU = 1900;
    private static final DateTimeFormatter DINH_DANG_NGAY =
            DateTimeFormatter.ofPattern("d/M/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private String maSach;
    private String tenSach;
    private String tacGia;
    private int namXuatBan;
    private double donGia;
    private int soLuong;
    private int loaiSach;

    // Thuoc tinh bo sung tu Tuan 9
    private String ngayNhap;
    private String nhaXuatBan;

    public Sach() {}

    // Constructor Tuan 7 & 8
    public Sach(String maSach, String tenSach, String tacGia, int namXuatBan, int soLuong)
            throws DuLieuKhongHopLeException {
        this.maSach = kiemTraChuoiHopLe(maSach, "Ma sach");
        this.tenSach = kiemTraChuoiHopLe(tenSach, "Ten sach");
        this.tacGia = kiemTraChuoiHopLe(tacGia, "Tac gia");
        this.namXuatBan = kiemTraNamXuatBan(namXuatBan);
        this.soLuong = kiemTraSoLuong(soLuong);
    }

    // Constructor ke thua cho Tuan 9
    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan)
            throws DuLieuKhongHopLeException {
        this.maSach = kiemTraChuoiHopLe(maSach, "Ma sach");
        this.ngayNhap = kiemTraNgayNhap(ngayNhap);
        this.donGia = kiemTraDonGia(donGia);
        this.soLuong = kiemTraSoLuong(soLuong);
        this.nhaXuatBan = kiemTraChuoiHopLe(nhaXuatBan, "Nha xuat ban");
        this.tenSach = "Chua cap nhat";
        this.tacGia = "Chua cap nhat";
        this.namXuatBan = Year.now().getValue();
    }

    // Constructor day du thuoc tinh cho he thong quan ly thu vien hoan chinh
    public Sach(
            String maSach,
            String tenSach,
            String tacGia,
            int namXuatBan,
            String ngayNhap,
            double donGia,
            int soLuong,
            String nhaXuatBan)
            throws DuLieuKhongHopLeException {
        this.maSach = kiemTraChuoiHopLe(maSach, "Ma sach");
        this.tenSach = kiemTraChuoiHopLe(tenSach, "Ten sach");
        this.tacGia = kiemTraChuoiHopLe(tacGia, "Tac gia");
        this.namXuatBan = kiemTraNamXuatBan(namXuatBan);
        this.ngayNhap = kiemTraNgayNhap(ngayNhap);
        this.donGia = kiemTraDonGia(donGia);
        this.soLuong = kiemTraSoLuong(soLuong);
        this.nhaXuatBan = kiemTraChuoiHopLe(nhaXuatBan, "Nha xuat ban");
    }

    // --- Cac phuong thuc kiem tra du lieu & phat sinh ngoai le ---
    public static String kiemTraChuoiHopLe(String giaTri, String tenTruong)
            throws DuLieuKhongHopLeException {
        if (giaTri == null || giaTri.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException(tenTruong + " khong duoc de trong!");
        }
        String sach = giaTri.trim();
        if (sach.contains("|")) {
            throw new DuLieuKhongHopLeException(tenTruong + " khong duoc chua ky tu '|'!");
        }
        return sach;
    }

    public static int kiemTraNamXuatBan(int namXuatBan) throws DuLieuKhongHopLeException {
        int namHienTai = Year.now().getValue();
        if (namXuatBan < NAM_XUAT_BAN_TOI_THIEU || namXuatBan > namHienTai) {
            throw new DuLieuKhongHopLeException(
                    "Nam xuat ban phai nam trong khoang " + NAM_XUAT_BAN_TOI_THIEU + " - " + namHienTai + "!");
        }
        return namXuatBan;
    }

    public static int kiemTraSoLuong(int soLuong) throws DuLieuKhongHopLeException {
        if (soLuong < 0) {
            throw new DuLieuKhongHopLeException("So luong sach khong duoc am!");
        }
        return soLuong;
    }

    public static double kiemTraDonGia(double donGia) throws DuLieuKhongHopLeException {
        if (!Double.isFinite(donGia) || donGia <= 0) {
            throw new DuLieuKhongHopLeException("Don gia phai la so duong lon hon 0!");
        }
        return donGia;
    }

    public static String kiemTraNgayNhap(String ngayNhap) throws DuLieuKhongHopLeException {
        String sach = kiemTraChuoiHopLe(ngayNhap, "Ngay nhap");
        try {
            LocalDate date = LocalDate.parse(sach, DINH_DANG_NGAY);
            if (date.getYear() < NAM_XUAT_BAN_TOI_THIEU) {
                throw new DuLieuKhongHopLeException(
                        "Nam nhap sach khong duoc nho hon " + NAM_XUAT_BAN_TOI_THIEU + "!");
            }
            return sach;
        } catch (DateTimeParseException e) {
            throw new DuLieuKhongHopLeException("Ngay nhap khong dung dinh dang dd/MM/yyyy (vi du: 15/10/2026)!");
        }
    }

    // --- Tien ich nhap lieu an toan tu ban phim ---
    /** Doc so nguyen tu ban phim va lap lai neu nhap sai dinh dang. */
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

    /** Doc so thuc huu han tu ban phim va lap lai neu nhap sai dinh dang. */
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
                // Thong bao loi ben duoi va yeu cau nhap lai
            }
            System.out.println("Gia tri khong hop le! Vui long nhap so hop le.");
        }
    }

    @FunctionalInterface
    protected interface GanGiaTriAction {
        void thucHien() throws DuLieuKhongHopLeException;
    }

    /** Lap lai thao tac nhap cho den khi gia tri vuot qua kiem tra hop le. */
    protected static void nhapDenKhiHopLe(GanGiaTriAction action) {
        while (true) {
            try {
                action.thucHien();
                return;
            } catch (DuLieuKhongHopLeException e) {
                System.out.println("Loi du lieu: " + e.getMessage() + " Vui long nhap lai.");
            }
        }
    }

    // --- Getters & Setters ---
    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) throws DuLieuKhongHopLeException {
        this.maSach = kiemTraChuoiHopLe(maSach, "Ma sach");
    }

    public String getTenSach() { return tenSach; }
    public void setTenSach(String tenSach) throws DuLieuKhongHopLeException {
        this.tenSach = kiemTraChuoiHopLe(tenSach, "Ten sach");
    }

    public String getTieuDe() { return getTenSach(); }
    public void setTieuDe(String tieuDe) throws DuLieuKhongHopLeException {
        setTenSach(tieuDe);
    }

    public String getTacGia() { return tacGia; }
    public void setTacGia(String tacGia) throws DuLieuKhongHopLeException {
        this.tacGia = kiemTraChuoiHopLe(tacGia, "Tac gia");
    }

    public int getNamXuatBan() { return namXuatBan; }
    public void setNamXuatBan(int namXuatBan) throws DuLieuKhongHopLeException {
        this.namXuatBan = kiemTraNamXuatBan(namXuatBan);
    }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) throws DuLieuKhongHopLeException {
        this.donGia = kiemTraDonGia(donGia);
    }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) throws DuLieuKhongHopLeException {
        this.soLuong = kiemTraSoLuong(soLuong);
    }

    public int getLoaiSach() { return loaiSach; }
    public void setLoaiSach(int loaiSach) { this.loaiSach = loaiSach; }

    public String getNgayNhap() { return ngayNhap; }
    public void setNgayNhap(String ngayNhap) throws DuLieuKhongHopLeException {
        this.ngayNhap = kiemTraNgayNhap(ngayNhap);
    }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) throws DuLieuKhongHopLeException {
        this.nhaXuatBan = kiemTraChuoiHopLe(nhaXuatBan, "Nha xuat ban");
    }

    /** Kiem tra toan bo du lieu bat buoc cua sach va nem ngoai le neu con thieu/sai. */
    public void kiemTraDuLieu() throws DuLieuKhongHopLeException {
        kiemTraChuoiHopLe(maSach, "Ma sach");
        kiemTraChuoiHopLe(tenSach, "Ten sach");
        kiemTraChuoiHopLe(tacGia, "Tac gia");
        kiemTraNamXuatBan(namXuatBan);
        kiemTraNgayNhap(ngayNhap);
        kiemTraDonGia(donGia);
        kiemTraSoLuong(soLuong);
        kiemTraChuoiHopLe(nhaXuatBan, "Nha xuat ban");
    }

    // --- Phuong thuc truu tuong & nhap/xuat ke thua cho cac lop con ---
    public abstract void nhapThongTin();

    public void nhapThongTinKeThua(Scanner sc) {
        nhapDenKhiHopLe(() -> {
            System.out.print("Nhap ma sach: ");
            setMaSach(sc.nextLine());
        });
        nhapDenKhiHopLe(() -> {
            System.out.print("Nhap ten sach: ");
            setTenSach(sc.nextLine());
        });
        nhapDenKhiHopLe(() -> {
            System.out.print("Nhap tac gia: ");
            setTacGia(sc.nextLine());
        });
        nhapDenKhiHopLe(() -> setNamXuatBan(nhapSoNguyen(sc, "Nhap nam xuat ban: ")));
        nhapDenKhiHopLe(() -> {
            System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
            setNgayNhap(sc.nextLine());
        });
        nhapDenKhiHopLe(() -> setDonGia(nhapSoThuc(sc, "Nhap don gia: ")));
        nhapDenKhiHopLe(() -> setSoLuong(nhapSoNguyen(sc, "Nhap so luong: ")));
        nhapDenKhiHopLe(() -> {
            System.out.print("Nhap nha xuat ban: ");
            setNhaXuatBan(sc.nextLine());
        });
    }

    public void hienThiThongTinKeThua() {
        hienThiThongTin();
    }

    // --- Cac phuong thuc tu Tuan 3 -> 8 (giu tuong thich) ---
    public void nhapThongTin(Scanner sc) {
        nhapThongTinCoBan(sc);
        nhapDenKhiHopLe(() -> setDonGia(nhapSoThuc(sc, "Nhap don gia: ")));

        System.out.println("--- Chon loai sach ---");
        System.out.println("1. Sach giao khoa");
        System.out.println("2. Sach tham khao");
        System.out.println("3. Sach chuyen nganh");
        System.out.println("4. Sach khac");
        setLoaiSach(nhapSoNguyen(sc, "Vui long nhap lua chon (1-4): "));
    }

    public void nhapThongTinCoBan(Scanner sc) {
        nhapDenKhiHopLe(() -> {
            System.out.print("Nhap ma sach: ");
            setMaSach(sc.nextLine());
        });
        nhapDenKhiHopLe(() -> {
            System.out.print("Nhap ten sach: ");
            setTenSach(sc.nextLine());
        });
        nhapDenKhiHopLe(() -> {
            System.out.print("Nhap tac gia: ");
            setTacGia(sc.nextLine());
        });
        nhapDenKhiHopLe(() -> setNamXuatBan(nhapSoNguyen(sc, "Nhap nam xuat ban: ")));
        nhapDenKhiHopLe(() -> setSoLuong(nhapSoNguyen(sc, "Nhap so luong: ")));
    }

    public void hienThiThongTin() {
        System.out.println("\n----- THONG TIN SACH -----");
        System.out.println("Ma sach: " + getMaSach());
        System.out.println("Ten sach: " + getTenSach());
        System.out.println("Tac gia: " + getTacGia());
        System.out.println("Nam xuat ban: " + getNamXuatBan());
        System.out.println("So luong: " + getSoLuong());
        if (ngayNhap != null && !ngayNhap.isEmpty()) {
            System.out.println("Ngay nhap: " + getNgayNhap());
        }
        if (nhaXuatBan != null && !nhaXuatBan.isEmpty()) {
            System.out.println("Nha xuat ban: " + getNhaXuatBan());
        }
        if (donGia > 0) {
            System.out.println("Don gia: " + getDonGia());
            if (loaiSach > 0) {
                System.out.println("Loai sach: " + layTenLoaiSach());
            }
        }
    }

    @Override
    public abstract double tinhThanhTien();

    protected static String safeText(String value) {
        return (value == null || value.isEmpty()) ? "Chua cap nhat" : value;
    }

    protected static String dinhDangSoFile(double value) {
        if (value == Math.rint(value)) {
            return String.format(Locale.US, "%.0f", value);
        }
        return String.format(Locale.US, "%.2f", value);
    }

    protected String toBaseFileFields() {
        return String.join(
                "|",
                safeText(maSach),
                safeText(tenSach),
                safeText(tacGia),
                String.valueOf(namXuatBan),
                safeText(ngayNhap),
                dinhDangSoFile(donGia),
                String.valueOf(soLuong),
                safeText(nhaXuatBan));
    }

    /** Chuyen thong tin sach thanh 1 dong chuan de ghi vao SACH.TXT. */
    public String toFileString() {
        return "SACH|" + toBaseFileFields() + "|";
    }

    @Override
    public String toString() {
        return String.format(
                "Ma: %s | Ten sach: %s | Tac gia: %s | Nam XB: %d | Ngay nhap: %s | Don gia: %,.0f VND | So luong: %d | NXB: %s",
                safeText(maSach),
                safeText(tenSach),
                safeText(tacGia),
                namXuatBan,
                safeText(ngayNhap),
                donGia,
                soLuong,
                safeText(nhaXuatBan));
    }

    public double tinhPhiVanChuyen() {
        return tinhThanhTien() * 0.05;
    }

    public double tinhTongTienNhap() {
        return tinhThanhTien() + tinhPhiVanChuyen();
    }

    public boolean kiemTraHopLe() {
        int currentYear = Year.now().getValue();
        return this.donGia > 0
                && this.soLuong >= 0
                && this.namXuatBan >= NAM_XUAT_BAN_TOI_THIEU
                && this.namXuatBan <= currentYear;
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
