package edu.hcmue.edureg;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Bài 9.3 – Kiểm thử HocLuc.xepLoaiHocLuc bằng BVA 3 giá trị (bước 0,01).
 * Quy tắc: < 0 hoặc > 4 "Không hợp lệ"; >= 3,6 Xuất sắc; >= 3,2 Giỏi;
 *          >= 2,5 Khá; >= 2,0 Trung bình; còn lại Yếu.
 */
@DisplayName("Bài 9.3 – HocLuc.xepLoaiHocLuc (BVA)")
class HocLucTest {

    @ParameterizedTest(name = "[{index}] {0} → {1}")
    @DisplayName("Giá trị biên 0; 2,0; 2,5; 3,2; 3,6; 4 và giá trị không hợp lệ")
    @CsvSource({
        // Biên dưới của miền hợp lệ: 0
        "-1.0,  'Không hợp lệ'",
        "-0.01, 'Không hợp lệ'",
        "0.0,   'Yếu'",
        "0.01,  'Yếu'",
        // Biên 2,0 (Yếu | Trung bình)
        "1.99,  'Yếu'",
        "2.0,   'Trung bình'",
        "2.01,  'Trung bình'",
        // Biên 2,5 (Trung bình | Khá)
        "2.49,  'Trung bình'",
        "2.5,   'Khá'",
        "2.51,  'Khá'",
        // Biên 3,2 (Khá | Giỏi)
        "3.19,  'Khá'",
        "3.2,   'Giỏi'",
        "3.21,  'Giỏi'",
        // Biên 3,6 (Giỏi | Xuất sắc)
        "3.59,  'Giỏi'",
        "3.6,   'Xuất sắc'",
        "3.61,  'Xuất sắc'",
        // Biên trên của miền hợp lệ: 4
        "3.99,  'Xuất sắc'",
        "4.0,   'Xuất sắc'",
        "4.01,  'Không hợp lệ'",
        "5.0,   'Không hợp lệ'"
    })
    void xepLoaiTaiCacBien(double diemTB4, String mongDoi) {
        // Act
        String thucTe = HocLuc.xepLoaiHocLuc(diemTB4);
        // Assert
        assertEquals(mongDoi, thucTe);
    }
}
