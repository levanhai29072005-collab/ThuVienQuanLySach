package model;

import exception.DuLieuKhongHopLeException;
import exception.KhongTimThaySachException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Lop quan ly danh sach sach bang ArrayList, ho tro CRUD, thong ke, xu ly ngoai le va doc/ghi file SACH.TXT.
 */
public class DSSach {
    public static final String TEN_FILE_MAC_DINH = "SACH.TXT";

    private final ArrayList<Sach> danhSach = new ArrayList<>();

    /** Ket qua doc va kiem tra du lieu tu file van ban. */
    public static class KetQuaDocFile {
        private final int soDongHopLe;
        private final List<String> danhSachLoi;

        public KetQuaDocFile(int soDongHopLe, List<String> danhSachLoi) {
            this.soDongHopLe = soDongHopLe;
            this.danhSachLoi = Collections.unmodifiableList(danhSachLoi);
        }

        public int getSoDongHopLe() {
            return soDongHopLe;
        }

        public List<String> getDanhSachLoi() {
            return danhSachLoi;
        }
    }

    /** Xac dinh duong dan SACH.TXT phu hop du chay tu ThuVienQuanLySach hay thu muc cha THLTHDT. */
    public static String xacDinhDuongDanFile(String tenFile) {
        File fileHienTai = new File(tenFile);
        if (fileHienTai.exists()) {
            return fileHienTai.getPath();
        }
        File thuMucCon = new File("ThuVienQuanLySach");
        if (thuMucCon.isDirectory()) {
            return new File(thuMucCon, tenFile).getPath();
        }
        return tenFile;
    }

    public List<Sach> getDanhSach() {
        return Collections.unmodifiableList(danhSach);
    }

    public boolean isEmpty() {
        return danhSach.isEmpty();
    }

    public int soLuongDauSach() {
        return danhSach.size();
    }

    public boolean tonTaiMaSach(String maSach) {
        return timViTriTheoMa(maSach) >= 0;
    }

    private int timViTriTheoMa(String maSach) {
        if (maSach == null) {
            return -1;
        }
        String maChuanHoa = maSach.trim();
        for (int i = 0; i < danhSach.size(); i++) {
            Sach s = danhSach.get(i);
            if (s != null && s.getMaSach() != null
                    && s.getMaSach().trim().equalsIgnoreCase(maChuanHoa)) {
                return i;
            }
        }
        return -1;
    }

    public void themSach(Sach sach) throws DuLieuKhongHopLeException {
        if (sach == null) {
            throw new DuLieuKhongHopLeException("Doi tuong sach khong duoc null!");
        }
        sach.kiemTraDuLieu();
        if (tonTaiMaSach(sach.getMaSach())) {
            throw new DuLieuKhongHopLeException(
                    "Ma sach '" + sach.getMaSach() + "' da ton tai trong thu vien!");
        }
        danhSach.add(sach);
    }

    public Sach timKiemTheoMa(String maSach)
            throws DuLieuKhongHopLeException, KhongTimThaySachException {
        String maChuanHoa = Sach.kiemTraChuoiHopLe(maSach, "Ma sach can tim");
        int idx = timViTriTheoMa(maChuanHoa);
        if (idx < 0) {
            throw new KhongTimThaySachException("Khong tim thay sach co ma: " + maChuanHoa);
        }
        return danhSach.get(idx);
    }

    public ArrayList<Sach> timKiemTheoTieuDe(String tuKhoa)
            throws DuLieuKhongHopLeException, KhongTimThaySachException {
        String tuKhoaChuanHoa = Sach.kiemTraChuoiHopLe(tuKhoa, "Tu khoa tim kiem").toLowerCase();
        ArrayList<Sach> ketQua = new ArrayList<>();
        for (Sach s : danhSach) {
            String tieuDe = s.getTieuDe() != null ? s.getTieuDe().toLowerCase() : "";
            String tacGia = s.getTacGia() != null ? s.getTacGia().toLowerCase() : "";
            if (tieuDe.contains(tuKhoaChuanHoa) || tacGia.contains(tuKhoaChuanHoa)) {
                ketQua.add(s);
            }
        }
        if (ketQua.isEmpty()) {
            throw new KhongTimThaySachException(
                    "Khong tim thay sach nao co tieu de hoac tac gia chua: " + tuKhoa.trim());
        }
        return ketQua;
    }

    public void suaSach(String maSachCu, Sach sachMoi)
            throws DuLieuKhongHopLeException, KhongTimThaySachException {
        String maCuChuanHoa = Sach.kiemTraChuoiHopLe(maSachCu, "Ma sach can sua");
        int idx = timViTriTheoMa(maCuChuanHoa);
        if (idx < 0) {
            throw new KhongTimThaySachException(
                    "Khong tim thay sach co ma '" + maCuChuanHoa + "' de sua!");
        }
        if (sachMoi == null) {
            throw new DuLieuKhongHopLeException("Thong tin sach moi khong duoc null!");
        }
        sachMoi.kiemTraDuLieu();

        int idxTrung = timViTriTheoMa(sachMoi.getMaSach());
        if (idxTrung >= 0 && idxTrung != idx) {
            throw new DuLieuKhongHopLeException(
                    "Ma sach moi '" + sachMoi.getMaSach() + "' bi trung voi sach khac!");
        }
        danhSach.set(idx, sachMoi);
    }

    public Sach xoaSach(String maSach)
            throws DuLieuKhongHopLeException, KhongTimThaySachException {
        String maChuanHoa = Sach.kiemTraChuoiHopLe(maSach, "Ma sach can xoa");
        int idx = timViTriTheoMa(maChuanHoa);
        if (idx < 0) {
            throw new KhongTimThaySachException(
                    "Khong tim thay sach co ma '" + maChuanHoa + "' de xoa!");
        }
        return danhSach.remove(idx);
    }

    /** Hien thi danh sach sach bang tinh da hinh (toString cua tung lop con). */
    public void hienThiDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach thu vien hien dang trong!");
            return;
        }
        System.out.println("\n--- DANH SACH SACH TRONG THU VIEN (" + danhSach.size() + " dau sach) ---");
        for (int i = 0; i < danhSach.size(); i++) {
            System.out.println((i + 1) + ". " + danhSach.get(i));
        }
    }

    // --- Thong ke ---
    public double tinhTongTienSachGiaoKhoa() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTienSachThamKhao() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTienTatCaSach() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public int demSoDauSachTheoLoai(Class<? extends Sach> loai) {
        int dem = 0;
        for (Sach s : danhSach) {
            if (loai.isInstance(s)) {
                dem++;
            }
        }
        return dem;
    }

    public int tinhTongSoLuongBan() {
        int tong = 0;
        for (Sach s : danhSach) {
            tong += s.getSoLuong();
        }
        return tong;
    }

    public int tinhTongSoLuongTheoLoai(Class<? extends Sach> loai) {
        int tong = 0;
        for (Sach s : danhSach) {
            if (loai.isInstance(s)) {
                tong += s.getSoLuong();
            }
        }
        return tong;
    }

    public ArrayList<Sach> timKiemTheoTenSach(String tuKhoa)
            throws DuLieuKhongHopLeException, KhongTimThaySachException {
        return timKiemTheoTieuDe(tuKhoa);
    }

    public double tinhTrungBinhDonGiaSachThamKhao() throws KhongTimThaySachException {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            throw new KhongTimThaySachException(
                    "Chua co Sach Tham Khao nao trong danh sach de tinh trung binh don gia!");
        }
        return tongDonGia / dem;
    }

    public ArrayList<SachGiaoKhoa> timSachGiaoKhoaTheoNXB(String nhaXuatBan)
            throws DuLieuKhongHopLeException, KhongTimThaySachException {
        String nxbChuanHoa = Sach.kiemTraChuoiHopLe(nhaXuatBan, "Ten nha xuat ban");
        ArrayList<SachGiaoKhoa> ketQua = new ArrayList<>();
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa sgk
                    && sgk.getNhaXuatBan() != null
                    && sgk.getNhaXuatBan().trim().equalsIgnoreCase(nxbChuanHoa)) {
                ketQua.add(sgk);
            }
        }
        if (ketQua.isEmpty()) {
            throw new KhongTimThaySachException(
                    "Khong tim thay Sach Giao Khoa nao cua NXB '" + nxbChuanHoa + "'!");
        }
        return ketQua;
    }

    public void sapXepTheoThanhTienGiamDan() {
        danhSach.sort(Comparator.comparingDouble(Sach::tinhThanhTien).reversed());
    }

    public void sapXepTheoNamXuatBanTangDan() {
        danhSach.sort(Comparator.comparingInt(Sach::getNamXuatBan));
    }

    // --- Doc / Ghi File SACH.TXT ---
    public void ghiFile(String filePath) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, StandardCharsets.UTF_8))) {
            bw.write("# LOAI|MA_SACH|TIEU_DE|TAC_GIA|NAM_XB|NGAY_NHAP|DON_GIA|SO_LUONG|NXB|THUOC_TINH_RIENG");
            bw.newLine();
            for (Sach s : danhSach) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    public KetQuaDocFile docFile(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new IOException("Khong tim thay file: " + filePath);
        }

        ArrayList<Sach> danhSachMoi = new ArrayList<>();
        ArrayList<String> danhSachLoi = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            String line;
            int soDong = 0;
            while ((line = br.readLine()) != null) {
                soDong++;
                String dongSach = line.trim();
                if (dongSach.isEmpty() || dongSach.startsWith("#")) {
                    continue;
                }
                try {
                    Sach sach = phanTichDongDuLieu(dongSach, danhSachMoi);
                    danhSachMoi.add(sach);
                } catch (DuLieuKhongHopLeException | NumberFormatException e) {
                    danhSachLoi.add("Dong " + soDong + ": " + e.getMessage());
                }
            }
        }

        danhSach.clear();
        danhSach.addAll(danhSachMoi);
        return new KetQuaDocFile(danhSachMoi.size(), danhSachLoi);
    }

    private Sach phanTichDongDuLieu(String line, List<Sach> danhSachTam)
            throws DuLieuKhongHopLeException {
        String[] parts = line.split("\\|", -1);
        if (parts.length != 10) {
            throw new DuLieuKhongHopLeException(
                    "Sai so cot du lieu (can 10 cot phan cach boi '|', tim thay " + parts.length + ").");
        }

        String loai = parts[0].trim().toUpperCase();
        String maSach = Sach.kiemTraChuoiHopLe(parts[1], "Ma sach");
        for (Sach daCo : danhSachTam) {
            if (daCo.getMaSach().equalsIgnoreCase(maSach)) {
                throw new DuLieuKhongHopLeException("Trung ma sach '" + maSach + "' trong file.");
            }
        }

        String tieuDe = parts[2].trim();
        String tacGia = parts[3].trim();
        int namXuatBan;
        double donGia;
        int soLuong;
        try {
            namXuatBan = Integer.parseInt(parts[4].trim());
            donGia = Double.parseDouble(parts[6].trim());
            soLuong = Integer.parseInt(parts[7].trim());
        } catch (NumberFormatException e) {
            throw new DuLieuKhongHopLeException("Gia tri so (nam XB / don gia / so luong) khong hop le.");
        }

        String ngayNhap = parts[5].trim();
        String nhaXuatBan = parts[8].trim();
        String thuocTinhRieng = parts[9].trim();

        if ("SGK".equals(loai)) {
            return new SachGiaoKhoa(
                    maSach, tieuDe, tacGia, namXuatBan, ngayNhap, donGia, soLuong, nhaXuatBan, thuocTinhRieng);
        }
        if ("STK".equals(loai)) {
            double thue;
            try {
                thue = Double.parseDouble(thuocTinhRieng);
            } catch (NumberFormatException e) {
                throw new DuLieuKhongHopLeException("Thue sach tham khao khong hop le: " + thuocTinhRieng);
            }
            return new SachThamKhao(
                    maSach, tieuDe, tacGia, namXuatBan, ngayNhap, donGia, soLuong, nhaXuatBan, thue);
        }
        throw new DuLieuKhongHopLeException("Loai sach khong hop le '" + loai + "' (chi nhan SGK hoac STK).");
    }
}
