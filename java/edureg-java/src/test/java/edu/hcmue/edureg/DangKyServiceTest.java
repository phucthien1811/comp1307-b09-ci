package edu.hcmue.edureg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("R04.1 – Giới hạn tối đa 25 tín chỉ")
class DangKyServiceTest {

    private static final String MSSV = "4701104001";
    private static final String MA_HP = "COMP1307";

    @Mock
    private HocPhanRepository repo;      // đối tượng giả lập (mock)
    private DangKyService service;

    @BeforeEach
    void setUp() {
        service = new DangKyService(repo);
    }

    @ParameterizedTest(name = "{0}: đã có {1} TC + {2} TC → {3}")
    @CsvSource({
        "DK01, 21, 3, true",
        "DK02, 22, 3, true",
        "DK03, 23, 3, false"
    })
    void kiemTraBien25TinChi(String ma, int daCo, int them, boolean mongDoi) {
        // Arrange
        when(repo.tongTinChiDaDangKy(MSSV)).thenReturn(daCo);
        when(repo.soTinChi(MA_HP)).thenReturn(them);

        // Act
        boolean thucTe = service.coTheDangKy(MSSV, MA_HP);

        // Assert
        assertEquals(mongDoi, thucTe);
    }

    @Test
    @DisplayName("Dịch vụ truy vấn kho dữ liệu đúng một lần cho mỗi thông tin")
    void goiKhoDuLieuDungCach() {
        when(repo.tongTinChiDaDangKy(MSSV)).thenReturn(10);
        when(repo.soTinChi(MA_HP)).thenReturn(3);

        service.coTheDangKy(MSSV, MA_HP);

        verify(repo, times(1)).tongTinChiDaDangKy(MSSV);
        verify(repo, times(1)).soTinChi(MA_HP);
        verifyNoMoreInteractions(repo);
    }
}
