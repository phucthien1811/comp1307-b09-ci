package edu.hcmue.edureg;

/** Chương 8 (mục 8.3.3) – ví dụ điều kiện ghép, dùng để luyện bao phủ điều kiện, MC/DC. */
public final class CanhBaoHocVu {
    private CanhBaoHocVu() { }

    // Cảnh báo học vụ nếu điểm trung bình dưới 1,0 HOẶC nợ quá 24 tín chỉ
    public static boolean canhBaoHocVu(double diemTB, int soTinChiNo) {
        if (diemTB < 1.0 || soTinChiNo > 24) {   // điều kiện A || điều kiện B
            return true;
        }
        return false;
    }
}
