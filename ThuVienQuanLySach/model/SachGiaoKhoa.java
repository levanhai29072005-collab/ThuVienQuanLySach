package model;

import exception.DuLieuKhongHopLeException;
import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoac "cu"

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(
            String maSach,
            String ngayNhap,
            double donGia,
            int soLuong,
            String nhaXuatBan,
            String tinhTrang)
            throws DuLieuKhongHopLeException {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = kiemTraTinhTrang(tinhTrang);
    }

    public SachGiaoKhoa(
            String maSach,
            String tenSach,
            String tacGia,
            int namXuatBan,
            String ngayNhap,
            double donGia,
            int soLuong,
            String nhaXuatBan,
            String tinhTrang)
            throws DuLieuKhongHopLeException {
        super(maSach, tenSach, tacGia, namXuatBan, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = kiemTraTinhTrang(tinhTrang);
    }

    public static String kiemTraTinhTrang(String tinhTrang) throws DuLieuKhongHopLeException {
        String chuanHoa = kiemTraChuoiHopLe(tinhTrang, "Tinh trang sach giao khoa").toLowerCase();
        if (!chuanHoa.equals("moi") && !chuanHoa.equals("cu")) {
            throw new DuLieuKhongHopLeException(
                    "Tinh trang sach giao khoa chi duoc la 'moi' hoac 'cu'!");
        }
        return chuanHoa;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) throws DuLieuKhongHopLeException {
        this.tinhTrang = kiemTraTinhTrang(tinhTrang);
    }

    @Override
    public void kiemTraDuLieu() throws DuLieuKhongHopLeException {
        super.kiemTraDuLieu();
        setTinhTrang(this.tinhTrang);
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
        nhapDenKhiHopLe(() -> {
            System.out.print("Nhap tinh trang (moi / cu): ");
            setTinhTrang(sc.nextLine());
        });
    }

    @Override
    public void hienThiThongTin() {
        System.out.println(this);
    }

    @Override
    public double tinhThanhTien() {
        double thanhTienGoc = getSoLuong() * getDonGia();
        if ("cu".equalsIgnoreCase(tinhTrang)) {
            return thanhTienGoc * 0.5;
        }
        return thanhTienGoc; // Sach moi tinh 100%
    }

    @Override
    public String toFileString() {
        return "SGK|" + toBaseFileFields() + "|" + safeText(tinhTrang);
    }

    @Override
    public String toString() {
        return String.format(
                "[Sach Giao Khoa] %s | Tinh trang: %s | Thanh tien: %,.0f VND",
                super.toString(),
                safeText(tinhTrang),
                tinhThanhTien());
    }
}
