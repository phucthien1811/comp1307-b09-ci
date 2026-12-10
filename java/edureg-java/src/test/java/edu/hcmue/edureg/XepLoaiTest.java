package edu.hcmue.edureg;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("R07 – Quy đổi điểm thang 10 sang điểm chữ")
class XepLoaiTest {

    @ParameterizedTest(name = "[{index}] Điểm {0} → {1}")
    @CsvFileSource(resources = "/diem-bva.csv", numLinesToSkip = 1)
    @DisplayName("Giá trị biên hợp lệ (BVA)")
    void quyDoiTaiCacBien(double diem, String mongDoi) {
        assertEquals(mongDoi, XepLoai.tuDiem(diem));
    }

    @ParameterizedTest(name = "Điểm {0} bị từ chối")
    @ValueSource(doubles = {-0.1, 10.1, -3, 12, Double.NaN})
    @DisplayName("Điểm ngoài khoảng 0–10 ném ngoại lệ")
    void diemKhongHopLe(double diem) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> XepLoai.tuDiem(diem));
        assertTrue(ex.getMessage().startsWith("Điểm không hợp lệ"));
    }

    @Test
    @DisplayName("Giá trị đại diện của mỗi lớp tương đương (EP)")
    void giaTriDaiDien() {
        assertAll(
            () -> assertEquals("F", XepLoai.tuDiem(2.0)),
            () -> assertEquals("D", XepLoai.tuDiem(4.8)),
            () -> assertEquals("C", XepLoai.tuDiem(6.2)),
            () -> assertEquals("B", XepLoai.tuDiem(7.6)),
            () -> assertEquals("A", XepLoai.tuDiem(9.3))
        );
    }
}
