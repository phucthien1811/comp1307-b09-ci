package edu.hcmue.edureg;

/** Chương 8 – phiên bản đơn giản hóa (chưa có diện C), dùng để vẽ CFG và đo độ bao phủ. */
public class HocPhi {
    public static final double DON_GIA = 500_000;

    public static double tinhHocPhi(int soTinChi, boolean thucHanh, char dien) {
        if (soTinChi <= 0) {                                        // nút 1
            throw new IllegalArgumentException("Số tín chỉ phải dương"); // nút 2
        }
        double hocPhi = soTinChi * DON_GIA;                         // nút 3
        if (thucHanh) {                                             // nút 3
            hocPhi = hocPhi * 1.2;                                  // nút 4
        }
        if (dien == 'A') {                                          // nút 5
            hocPhi = 0;                                             // nút 6
        } else if (dien == 'B') {                                   // nút 7
            hocPhi = hocPhi * 0.5;                                   // nút 8
        }
        return hocPhi;                                              // nút 9
    }
}
