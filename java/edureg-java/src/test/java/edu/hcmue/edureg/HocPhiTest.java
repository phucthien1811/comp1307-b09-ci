package edu.hcmue.edureg;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Thực hành 8.1 – Đo độ bao phủ cho HocPhi.tinhHocPhi.
 * Chạy từng lớp con bằng chuột phải → Run '...' with Coverage để ghi % dòng, % nhánh vào sheet BaoPhu.
 */
@DisplayName("TH 8.1 – HocPhi.tinhHocPhi")
class HocPhiTest {

    private static final double SAI_SO = 0.001;

    @Nested
    @DisplayName("Bước 1 – Bộ S (bao phủ câu lệnh): S1–S3")
    class BoS {
        @Test @DisplayName("S1 (0, false, 'N') → ngoại lệ")
        void s1() {
            assertThrows(IllegalArgumentException.class, () -> HocPhi.tinhHocPhi(0, false, 'N'));
        }

        @Test @DisplayName("S2 (3, true, 'A') → 0")
        void s2() {
            assertEquals(0, HocPhi.tinhHocPhi(3, true, 'A'), SAI_SO);
        }

        @Test @DisplayName("S3 (3, true, 'B') → 900.000")
        void s3() {
            assertEquals(900_000, HocPhi.tinhHocPhi(3, true, 'B'), SAI_SO);
        }
    }

    @Nested
    @DisplayName("Bước 2 – Bổ sung đến 100% bao phủ nhánh: S1–S3 + S4")
    class BoNhanh {
        @Test @DisplayName("S1 (0, false, 'N') → ngoại lệ")
        void s1() {
            assertThrows(IllegalArgumentException.class, () -> HocPhi.tinhHocPhi(0, false, 'N'));
        }

        @Test @DisplayName("S2 (3, true, 'A') → 0")
        void s2() {
            assertEquals(0, HocPhi.tinhHocPhi(3, true, 'A'), SAI_SO);
        }

        @Test @DisplayName("S3 (3, true, 'B') → 900.000")
        void s3() {
            assertEquals(900_000, HocPhi.tinhHocPhi(3, true, 'B'), SAI_SO);
        }

        @Test @DisplayName("S4 (3, false, 'N') → 1.500.000 – phủ nhánh Sai của thucHanh và của dien == 'B'")
        void s4() {
            assertEquals(1_500_000, HocPhi.tinhHocPhi(3, false, 'N'), SAI_SO);
        }
    }

    @Nested
    @DisplayName("Bước 3 – Tập đường cơ sở: P1–P5")
    class BoP {
        @Test @DisplayName("P1 (0, false, 'N') → ngoại lệ")
        void p1() {
            assertThrows(IllegalArgumentException.class, () -> HocPhi.tinhHocPhi(0, false, 'N'));
        }

        @Test @DisplayName("P2 (3, false, 'N') → 1.500.000")
        void p2() {
            assertEquals(1_500_000, HocPhi.tinhHocPhi(3, false, 'N'), SAI_SO);
        }

        @Test @DisplayName("P3 (3, true, 'N') → 1.800.000")
        void p3() {
            assertEquals(1_800_000, HocPhi.tinhHocPhi(3, true, 'N'), SAI_SO);
        }

        @Test @DisplayName("P4 (3, false, 'A') → 0")
        void p4() {
            assertEquals(0, HocPhi.tinhHocPhi(3, false, 'A'), SAI_SO);
        }

        @Test @DisplayName("P5 (3, false, 'B') → 750.000")
        void p5() {
            assertEquals(750_000, HocPhi.tinhHocPhi(3, false, 'B'), SAI_SO);
        }
    }
}
