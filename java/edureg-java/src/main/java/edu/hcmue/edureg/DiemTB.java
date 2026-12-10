package edu.hcmue.edureg;

/** Chương 8 – ví dụ kiểm thử dòng dữ liệu và kiểm thử vòng lặp. */
public class DiemTB {
    public static double tinhDiemTB(double[] diem, int[] tinChi) {
        double tong = 0;                                   // dòng 1
        int tongTC = 0;                                    // dòng 2
        for (int i = 0; i < diem.length; i++) {            // dòng 3
            tong += diem[i] * tinChi[i];                   // dòng 4
            tongTC += tinChi[i];                           // dòng 5
        }
        if (tongTC == 0) {                                 // dòng 6
            return 0;                                      // dòng 7
        }
        return Math.round(tong / tongTC * 100) / 100.0;    // dòng 8
    }
}
