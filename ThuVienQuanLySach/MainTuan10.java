import java.util.ArrayList;
import java.util.Scanner;
import model.Sach;
import model.SachGiaoKhoa;
import model.SachThamKhao;

public class MainTuan10 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<Sach> danhSachSach = new ArrayList<>();
            int luaChon;

            do {
                System.out.println("\n===== QUAN LY SACH (INTERFACE & ABSTRACT) =====");
                System.out.println("1. Nhap Sach Giao Khoa");
                System.out.println("2. Nhap Sach Tham Khao");
                System.out.println("3. Xuat danh sach tat ca sach");
                System.out.println("4. Tinh tong tien tat ca cac cuon sach trong thu vien");
                System.out.println("0. Thoat");
                System.out.print("Chon chuc nang (0-4): ");
                luaChon = Integer.parseInt(sc.nextLine());

                switch (luaChon) {
                    case 1 -> {
                        SachGiaoKhoa sgk = new SachGiaoKhoa();
                        sgk.nhapThongTinKeThua(sc);
                        danhSachSach.add(sgk);
                    }
                    case 2 -> {
                        SachThamKhao stk = new SachThamKhao();
                        stk.nhapThongTinKeThua(sc);
                        danhSachSach.add(stk);
                    }
                    case 3 -> {
                        if (danhSachSach.isEmpty()) {
                            System.out.println("Thu vien chua co sach nao!");
                        } else {
                            for (Sach s : danhSachSach) {
                                s.hienThiThongTinKeThua();
                            }
                        }
                    }
                    case 4 -> {
                        double tongTien = 0;
                        for (Sach s : danhSachSach) {
                            tongTien += s.tinhThanhTien();
                        }
                        System.out.printf("=> Tong tien tat ca sach trong thu vien: %,.0f VND\n", tongTien);
                    }
                    case 0 -> System.out.println("Da thoat chuong trinh!");
                    default -> System.out.println("Lua chon khong hop le!");
                }
            } while (luaChon != 0);
        }
    }
}