// XepLoai.java – điểm đầu vào có tối đa 1 chữ số thập phân
package edu.hcmue.edureg;

public final class XepLoai {
    private XepLoai() { }

    public static String tuDiem(double diem) {
        if (Double.isNaN(diem) || diem < 0 || diem > 10) {
            throw new IllegalArgumentException("Điểm không hợp lệ: " + diem);
        }
        if (diem >= 8.5) return "A";
        if (diem >= 7.0) return "B";
        if (diem >= 5.5) return "C";
        if (diem >= 4.0) return "D";
        return "F";
    }
}
