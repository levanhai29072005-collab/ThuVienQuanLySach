import exception.DuLieuKhongHopLeException;
import exception.KhongTimThaySachException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import model.DSSach;
import model.DSSach.KetQuaDocFile;
import model.Sach;
import model.SachGiaoKhoa;
import model.SachThamKhao;

/**
 * Chuong trinh hoan thien Quan Ly Thu Vien Sach (Cot 1 -> Cot 4).
 */
public class Main {
    private static Sach nhapSachTheoLoai(Scanner sc, int loaiSach) {
        Sach sach = (loaiSach == 1) ? new SachGiaoKhoa() : new SachThamKhao();
        sach.nhapThongTin(sc);
        return sach;
    }

    private static int chonLoaiSach(Scanner sc) {
        while (true) {
            System.out.println("Chon loai sach:");
            System.out.println("1. Sach Giao Khoa");
            System.out.println("2. Sach Tham Khao");
            int loai = Sach.nhapSoNguyen(sc, "Nhap lua chon (1-2): ");
            if (loai == 1 || loai == 2) {
                return loai;
            }
            System.out.println("Lua chon khong hop le! Chi chon 1 hoac 2.");
        }
    }

    private static void taiDuLieuKhoiDau(DSSach dsSach, String duongDanFile) {
        File file = new File(duongDanFile);
        if (!file.exists()) {
            return;
        }
        try {
            KetQuaDocFile ketQua = dsSach.docFile(duongDanFile);
            System.out.println("Da tu dong tai " + ketQua.getSoDongHopLe() + " cuon sach tu " + duongDanFile);
            hienThiLoiDocFile(ketQua);
        } catch (IOException e) {
            System.out.println("Khong the tai file mac dinh " + duongDanFile + ": " + e.getMessage());
        }
    }

    private static void hienThiLoiDocFile(KetQuaDocFile ketQua) {
        if (!ketQua.getDanhSachLoi().isEmpty()) {
            System.out.println("Phat hien " + ketQua.getDanhSachLoi().size() + " dong du lieu loi trong file:");
            for (String loi : ketQua.getDanhSachLoi()) {
                System.out.println("  - " + loi);
            }
        }
    }

    private static void xuLyThemSach(Scanner sc, DSSach dsSach) {
        System.out.println("\n--- THEM SACH MOI ---");
        int loai = chonLoaiSach(sc);
        Sach sachMoi = nhapSachTheoLoai(sc, loai);
        try {
            dsSach.themSach(sachMoi);
            System.out.println("=> Da them sach thanh cong!");
        } catch (DuLieuKhongHopLeException e) {
            System.out.println("Loi khi them sach: " + e.getMessage());
        }
    }

    private static void xuLyTimKiem(Scanner sc, DSSach dsSach) {
        System.out.println("\n--- TIM KIEM SACH ---");
        System.out.println("1. Tim theo ma sach");
        System.out.println("2. Tim theo tieu de / tac gia");
        int chon = Sach.nhapSoNguyen(sc, "Chon kieu tim (1-2): ");
        try {
            if (chon == 1) {
                System.out.print("Nhap ma sach can tim: ");
                Sach s = dsSach.timKiemTheoMa(sc.nextLine());
                System.out.println("=> Ket qua: " + s);
            } else if (chon == 2) {
                System.out.print("Nhap tu khoa tieu de hoac tac gia: ");
                ArrayList<Sach> ketQua = dsSach.timKiemTheoTieuDe(sc.nextLine());
                System.out.println("=> Tim thay " + ketQua.size() + " cuon sach:");
                for (Sach s : ketQua) {
                    System.out.println("  " + s);
                }
            } else {
                System.out.println("Lua chon khong hop le!");
            }
        } catch (DuLieuKhongHopLeException | KhongTimThaySachException e) {
            System.out.println("Thong bao: " + e.getMessage());
        }
    }

    private static void xuLySuaSach(Scanner sc, DSSach dsSach) {
        System.out.println("\n--- SUA THONG TIN SACH ---");
        System.out.print("Nhap ma sach can sua: ");
        String maCu = sc.nextLine();
        try {
            Sach hienTai = dsSach.timKiemTheoMa(maCu);
            System.out.println("Thong tin hien tai: " + hienTai);
            System.out.println("Nhap thong tin cap nhat:");
            int loai = chonLoaiSach(sc);
            Sach sachMoi = nhapSachTheoLoai(sc, loai);
            dsSach.suaSach(maCu, sachMoi);
            System.out.println("=> Da cap nhat thong tin sach thanh cong!");
        } catch (DuLieuKhongHopLeException | KhongTimThaySachException e) {
            System.out.println("Khong the sua sach: " + e.getMessage());
        }
    }

    private static void xuLyXoaSach(Scanner sc, DSSach dsSach) {
        System.out.println("\n--- XOA SACH ---");
        System.out.print("Nhap ma sach can xoa: ");
        String maXoa = sc.nextLine();
        try {
            Sach daXoa = dsSach.xoaSach(maXoa);
            System.out.println("=> Da xoa sach: " + daXoa.getMaSach() + " - " + daXoa.getTenSach());
        } catch (DuLieuKhongHopLeException | KhongTimThaySachException e) {
            System.out.println("Khong the xoa sach: " + e.getMessage());
        }
    }

    private static void xuLyThongKe(DSSach dsSach) {
        System.out.println("\n--- THONG KE THU VIEN ---");
        System.out.println("Tong so dau sach: " + dsSach.soLuongDauSach()
                + " (SGK: " + dsSach.demSoDauSachTheoLoai(SachGiaoKhoa.class) + " dau sach / "
                + dsSach.tinhTongSoLuongTheoLoai(SachGiaoKhoa.class) + " cuon"
                + ", STK: " + dsSach.demSoDauSachTheoLoai(SachThamKhao.class) + " dau sach / "
                + dsSach.tinhTongSoLuongTheoLoai(SachThamKhao.class) + " cuon)");
        System.out.println("Tong so luong ban sao: " + dsSach.tinhTongSoLuongBan());
        System.out.printf("Tong tien Sach Giao Khoa: %,.0f VND\n", dsSach.tinhTongTienSachGiaoKhoa());
        System.out.printf("Tong tien Sach Tham Khao: %,.0f VND\n", dsSach.tinhTongTienSachThamKhao());
        System.out.printf("Tong tien tat ca sach:   %,.0f VND\n", dsSach.tinhTongTienTatCaSach());
    }

    private static void xuLyTrungBinhDonGiaSTK(DSSach dsSach) {
        System.out.println("\n--- TRUNG BINH DON GIA SACH THAM KHAO ---");
        try {
            double tb = dsSach.tinhTrungBinhDonGiaSachThamKhao();
            System.out.printf("Trung binh don gia Sach Tham Khao: %,.2f VND\n", tb);
        } catch (KhongTimThaySachException e) {
            System.out.println("Thong bao: " + e.getMessage());
        }
    }

    private static void xuLyXuatSGKTheoNXB(Scanner sc, DSSach dsSach) {
        System.out.println("\n--- XUAT SACH GIAO KHOA THEO NHA XUAT BAN ---");
        System.out.print("Nhap ten nha xuat ban can tim: ");
        String nxb = sc.nextLine();
        try {
            ArrayList<SachGiaoKhoa> ketQua = dsSach.timSachGiaoKhoaTheoNXB(nxb);
            System.out.println("=> Tim thay " + ketQua.size() + " Sach Giao Khoa cua NXB '" + nxb.trim() + "':");
            for (SachGiaoKhoa sgk : ketQua) {
                System.out.println("  " + sgk);
            }
        } catch (DuLieuKhongHopLeException | KhongTimThaySachException e) {
            System.out.println("Thong bao: " + e.getMessage());
        }
    }

    private static void xuLySapXep(Scanner sc, DSSach dsSach) {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sach trong, khong co gi de sap xep!");
            return;
        }
        System.out.println("\n--- SAP XEP DANH SACH ---");
        System.out.println("1. Theo thanh tien giam dan");
        System.out.println("2. Theo nam xuat ban tang dan");
        int chon = Sach.nhapSoNguyen(sc, "Chon tieu chi sap xep (1-2): ");
        if (chon == 1) {
            dsSach.sapXepTheoThanhTienGiamDan();
            dsSach.hienThiDanhSach();
        } else if (chon == 2) {
            dsSach.sapXepTheoNamXuatBanTangDan();
            dsSach.hienThiDanhSach();
        } else {
            System.out.println("Lua chon khong hop le!");
        }
    }

    private static void xuLyGhiFile(DSSach dsSach, String duongDanFile) {
        try {
            dsSach.ghiFile(duongDanFile);
            System.out.println("=> Da ghi " + dsSach.soLuongDauSach() + " cuon sach vao file: " + duongDanFile);
        } catch (IOException e) {
            System.out.println("Loi khi ghi file " + duongDanFile + ": " + e.getMessage());
        }
    }

    private static void xuLyDocFile(DSSach dsSach, String duongDanFile) {
        try {
            KetQuaDocFile ketQua = dsSach.docFile(duongDanFile);
            System.out.println("=> Da doc thanh cong " + ketQua.getSoDongHopLe() + " cuon sach tu file: " + duongDanFile);
            hienThiLoiDocFile(ketQua);
            dsSach.hienThiDanhSach();
        } catch (IOException e) {
            System.out.println("Loi khi doc file " + duongDanFile + ": " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        String duongDanFile = DSSach.xacDinhDuongDanFile(DSSach.TEN_FILE_MAC_DINH);
        DSSach dsSach = new DSSach();
        taiDuLieuKhoiDau(dsSach, duongDanFile);

        try (Scanner sc = new Scanner(System.in)) {
            int luaChon;
            do {
                System.out.println("\n================ QUAN LY THU VIEN SACH ================");
                System.out.println("1. Them sach moi (Sach Giao Khoa / Sach Tham Khao)");
                System.out.println("2. Hien thi danh sach sach (da hinh toString)");
                System.out.println("3. Tim kiem sach (theo ma / tieu de)");
                System.out.println("4. Sua thong tin sach theo ma");
                System.out.println("5. Xoa sach theo ma");
                System.out.println("6. Thong ke tong tien tung loai & tat ca sach");
                System.out.println("7. Tinh trung binh don gia Sach Tham Khao");
                System.out.println("8. Xuat Sach Giao Khoa theo nha xuat ban");
                System.out.println("9. Ghi danh sach sach vao file SACH.TXT");
                System.out.println("10. Doc va kiem tra du lieu tu file SACH.TXT");
                System.out.println("11. Sap xep danh sach sach");
                System.out.println("0. Thoat chuong trinh");
                System.out.println("=======================================================");
                luaChon = Sach.nhapSoNguyen(sc, "Nhap lua chon cua ban (0-11): ");

                switch (luaChon) {
                    case 1 -> xuLyThemSach(sc, dsSach);
                    case 2 -> dsSach.hienThiDanhSach();
                    case 3 -> xuLyTimKiem(sc, dsSach);
                    case 4 -> xuLySuaSach(sc, dsSach);
                    case 5 -> xuLyXoaSach(sc, dsSach);
                    case 6 -> xuLyThongKe(dsSach);
                    case 7 -> xuLyTrungBinhDonGiaSTK(dsSach);
                    case 8 -> xuLyXuatSGKTheoNXB(sc, dsSach);
                    case 9 -> xuLyGhiFile(dsSach, duongDanFile);
                    case 10 -> xuLyDocFile(dsSach, duongDanFile);
                    case 11 -> xuLySapXep(sc, dsSach);
                    case 0 -> System.out.println("Da thoat chuong trinh Quan Ly Thu Vien. Tam biet!");
                    default -> System.out.println("Lua chon khong hop le! Vui long chon tu 0 den 11.");
                }
            } while (luaChon != 0);
        }
    }
}
