import java.util.ArrayList;
import java.util.Scanner;
import model.Sach;
import model.SachGiaoKhoa;
import model.SachThamKhao;

public class MainTuan9 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<Sach> danhSachSach = new ArrayList<>();
            int luaChon;

            do {
                System.out.println("\n========== QUAN LY SACH KE THUA (TUAN 9) ==========");
                System.out.println("1. Nhap Sach Giao Khoa");
                System.out.println("2. Nhap Sach Tham Khao");
                System.out.println("3. Xuat danh sach tat ca cac loai sach");
                System.out.println("4. Tinh tong thanh tien cho tung loai sach");
                System.out.println("5. Tinh trung binh cong don gia cua Sach Tham Khao");
                System.out.println("6. Xuat ra cac Sach Giao Khoa cua nha xuat ban X");
                System.out.println("0. Thoat chuong trinh");
                System.out.println("===================================================");
                luaChon = Sach.nhapSoNguyen(sc, "Nhap lua chon cua ban (0-6): ");

                switch (luaChon) {
                    case 1 -> {
                        System.out.println("\n--- NHAP SACH GIAO KHOA ---");
                        SachGiaoKhoa sgk = new SachGiaoKhoa();
                        sgk.nhapThongTinKeThua(sc);
                        danhSachSach.add(sgk);
                        System.out.println("=> Da them Sach Giao Khoa thanh cong!");
                    }
                    case 2 -> {
                        System.out.println("\n--- NHAP SACH THAM KHAO ---");
                        SachThamKhao stk = new SachThamKhao();
                        stk.nhapThongTinKeThua(sc);
                        danhSachSach.add(stk);
                        System.out.println("=> Da them Sach Tham Khao thanh cong!");
                    }
                    case 3 -> {
                        System.out.println("\n--- DANH SACH CAC LOAI SACH ---");
                        if (danhSachSach.isEmpty()) {
                            System.out.println("Danh sach hien dang trong!");
                        } else {
                            for (Sach s : danhSachSach) {
                                s.hienThiThongTinKeThua();
                            }
                        }
                    }
                    case 4 -> {
                        double tongTienSGK = 0;
                        double tongTienSTK = 0;
                        for (Sach s : danhSachSach) {
                            if (s instanceof SachGiaoKhoa) {
                                tongTienSGK += s.tinhThanhTien();
                            } else if (s instanceof SachThamKhao) {
                                tongTienSTK += s.tinhThanhTien();
                            }
                        }
                        System.out.println("\n--- TONG THANH TIEN TUNG LOAI ---");
                        System.out.printf("Tong thanh tien Sach Giao Khoa: %,.0f VND\n", tongTienSGK);
                        System.out.printf("Tong thanh tien Sach Tham Khao: %,.0f VND\n", tongTienSTK);
                    }
                    case 5 -> {
                        double tongDonGiaSTK = 0;
                        int demSTK = 0;
                        for (Sach s : danhSachSach) {
                            if (s instanceof SachThamKhao) {
                                tongDonGiaSTK += s.getDonGia();
                                demSTK++;
                            }
                        }
                        System.out.println("\n--- TRUNG BINH CONG DON GIA SACH THAM KHAO ---");
                        if (demSTK == 0) {
                            System.out.println("Chua co Sach Tham Khao nao trong danh sach!");
                        } else {
                            System.out.printf("Trung binh cong don gia: %,.2f VND\n", (tongDonGiaSTK / demSTK));
                        }
                    }
                    case 6 -> {
                        System.out.print("\nNhap ten nha xuat ban X can tim: ");
                        String nxbCanTim = sc.nextLine().trim();
                        boolean timThay = false;
                        System.out.println("--- SACH GIAO KHOA CUA NXB '" + nxbCanTim + "' ---");
                        for (Sach s : danhSachSach) {
                            if (s instanceof SachGiaoKhoa
                                    && s.getNhaXuatBan() != null
                                    && s.getNhaXuatBan().trim().equalsIgnoreCase(nxbCanTim)) {
                                s.hienThiThongTinKeThua();
                                timThay = true;
                            }
                        }
                        if (!timThay) {
                            System.out.println("Khong tim thay Sach Giao Khoa nao cua NXB " + nxbCanTim);
                        }
                    }
                    case 0 -> System.out.println("Da thoat chuong trinh!");
                    default -> System.out.println("Lua chon khong hop le!");
                }
            } while (luaChon != 0);
        }
    }
}