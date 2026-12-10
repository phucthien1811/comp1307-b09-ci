package edu.hcmue.edureg;

/** Chương 8 – Bài 8.2: vẽ CFG, tính V(G), bao phủ nhánh, MC/DC cho quyết định đầu tiên. */
public final class HocLuc {
    private HocLuc() { }

    public static String xepLoaiHocLuc(double diemTB4) {
        if (diemTB4 < 0 || diemTB4 > 4) return "Không hợp lệ";
        String kq;
        if (diemTB4 >= 3.6) kq = "Xuất sắc";
        else if (diemTB4 >= 3.2) kq = "Giỏi";
        else if (diemTB4 >= 2.5) kq = "Khá";
        else if (diemTB4 >= 2.0) kq = "Trung bình";
        else kq = "Yếu";
        return kq;
    }
}
