package exception;

/**
 * Ngoai le phat sinh khi khong tim thay sach theo ma, tieu de hoac nha xuat ban.
 */
public class KhongTimThaySachException extends Exception {
    private static final long serialVersionUID = 1L;

    public KhongTimThaySachException(String message) {
        super(message);
    }
}
