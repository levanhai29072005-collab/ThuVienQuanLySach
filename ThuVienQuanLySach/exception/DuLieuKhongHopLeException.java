package exception;

/**
 * Ngoai le phat sinh khi du lieu sach khong hop le (ma trong/trung, nam XB, so luong, don gia, ngay nhap, thue...).
 */
public class DuLieuKhongHopLeException extends Exception {
    private static final long serialVersionUID = 1L;

    public DuLieuKhongHopLeException(String message) {
        super(message);
    }
}
