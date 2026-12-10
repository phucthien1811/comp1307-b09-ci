using EduReg.Core;

namespace EduReg.Tests;

/// <summary>
/// TH 9.4 – Bộ kiểm thử do AI (Claude, Anthropic) sinh theo prompt mẫu của phiếu, ngày 10/12/2026.
/// (1) Lớp tương đương / biên theo đặc tả R06:
///   soTinChi: ≤ 0 (không hợp lệ) | ≥ 1 (hợp lệ) – biên 0 / 1, thêm giá trị âm và giá trị lớn 25
///   thucHanh: true (hệ số 1,2) | false (hệ số 1,0)
///   dien: A (miễn 100%) | B (giảm 50%) | C (giảm 30%) | N (không giảm) | ký tự khác (không hợp lệ)
///   hocLai: true (không miễn giảm) | false
/// (3) Mong đợi = soTinChi × 500.000 × hệ số × (1 − tỉ lệ giảm), học lại thì tỉ lệ giảm = 0.
/// (4) Mã khớp đặc tả ở mọi điểm đã xét; đặc tả chưa nói diện viết thường ('a') xử lý thế nào –
///     mã hiện coi là không hợp lệ (ghi nhận là điểm cần làm rõ, không viết kiểm thử khẳng định).
/// </summary>
[TestFixture]
public class HocPhiAiTests
{
    [TestCase(1, false, 'N', false, 500_000,   TestName = "AI01_BienDuoi_1TinChi_LyThuyet")]   // 1 × 500.000 × 1,0
    [TestCase(25, false, 'N', false, 12_500_000, TestName = "AI02_25TinChi_LyThuyet")]         // 25 × 500.000
    [TestCase(2, true,  'N', false, 1_200_000, TestName = "AI03_ThucHanh_KhongGiam")]          // 2 × 500.000 × 1,2
    [TestCase(4, true,  'A', false, 0,         TestName = "AI04_ThucHanh_DienA")]              // miễn 100%
    [TestCase(4, false, 'B', false, 1_000_000, TestName = "AI05_LyThuyet_DienB")]              // 2.000.000 × 0,5
    [TestCase(4, true,  'B', false, 1_200_000, TestName = "AI06_ThucHanh_DienB")]              // 2.400.000 × 0,5
    [TestCase(2, false, 'C', false, 700_000,   TestName = "AI07_LyThuyet_DienC")]              // 1.000.000 × 0,7
    [TestCase(5, true,  'C', false, 2_100_000, TestName = "AI08_ThucHanh_DienC")]              // 3.000.000 × 0,7
    [TestCase(3, false, 'A', true,  1_500_000, TestName = "AI09_HocLai_DienA_KhongMien")]      // học lại: 1.500.000
    [TestCase(2, true,  'C', true,  1_200_000, TestName = "AI10_HocLai_ThucHanh_DienC")]       // học lại: 1.200.000
    public void TinhHocPhi_TheoDacTa(int soTinChi, bool thucHanh, char dien, bool hocLai, decimal mongDoi)
    {
        // Arrange – dữ liệu ở [TestCase]
        // Act
        decimal thucTe = HocPhi.TinhHocPhi(soTinChi, thucHanh, dien, hocLai);
        // Assert
        Assert.That(thucTe, Is.EqualTo(mongDoi));
    }

    [TestCase(0, TestName = "AI11_BienTren_KhongHopLe_0TinChi")]
    [TestCase(-2, TestName = "AI12_SoTinChiAm")]
    public void TinhHocPhi_SoTinChiKhongDuong_NemNgoaiLe(int soTinChi)
    {
        Assert.Throws<ArgumentOutOfRangeException>(() => HocPhi.TinhHocPhi(soTinChi, false, 'N'));
    }

    [TestCase('D', TestName = "AI13_DienD_KhongHopLe")]
    [TestCase(' ', TestName = "AI14_DienTrong_KhongHopLe")]
    public void TinhHocPhi_DienKhongHopLe_NemNgoaiLe(char dien)
    {
        Assert.Throws<ArgumentException>(() => HocPhi.TinhHocPhi(3, false, dien));
    }
}
