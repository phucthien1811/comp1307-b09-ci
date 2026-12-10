package edu.hcmue.edureg;

/**
 * Chương 8 – Bài 8.3: kiểm thử dòng dữ liệu và vòng lặp.
 * Mã này CỐ Ý có ít nhất 2 lỗi – nhiệm vụ của sinh viên là thiết kế ca kiểm thử phát hiện chúng.
 */
public final class MangSo {
    private MangSo() { }

    public static int timMax(int[] a) {
        int max = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) max = a[i];
        }
        return max;
    }
}
