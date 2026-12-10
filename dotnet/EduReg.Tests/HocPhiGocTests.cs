using EduReg.Core;

namespace EduReg.Tests;

/// <summary>Bộ gốc HP01–HP10 cho R06 (mẫu AAA, mong đợi tính từ đặc tả).</summary>
[TestFixture]
public class HocPhiGocTests
{
    [TestCase(3, false, 'N', false, 1_500_000, TestName = "HP01_LyThuyet_KhongMienGiam")]           // 3 × 500.000
    [TestCase(3, true,  'N', false, 1_800_000, TestName = "HP02_ThucHanh_HeSo12")]                  // 3 × 500.000 × 1,2
    [TestCase(3, false, 'A', false, 0,         TestName = "HP03_DienA_Mien100")]                    // miễn 100%
    [TestCase(3, false, 'B', false, 750_000,   TestName = "HP04_DienB_Giam50")]                     // 1.500.000 × 0,5
    [TestCase(3, false, 'C', false, 1_050_000, TestName = "HP05_DienC_Giam30")]                     // 1.500.000 × 0,7
    [TestCase(3, true,  'C', false, 1_260_000, TestName = "HP06_ThucHanh_DienC")]                   // 1.800.000 × 0,7
    [TestCase(3, true,  'B', true,  1_800_000, TestName = "HP07_HocLai_KhongDuocGiam")]             // học lại: giữ 1.800.000
    [TestCase(1, false, 'N', false, 500_000,   TestName = "HP09_BienDuoi_1TinChi")]                 // 1 × 500.000
    public void TinhHocPhi_HopLe(int soTinChi, bool thucHanh, char dien, bool hocLai, decimal mongDoi)
    {
        // Act
        decimal thucTe = HocPhi.TinhHocPhi(soTinChi, thucHanh, dien, hocLai);
        // Assert
        Assert.That(thucTe, Is.EqualTo(mongDoi));
    }

    [Test]
    public void HP08_SoTinChi0_NemNgoaiLe()
    {
        Assert.Throws<ArgumentOutOfRangeException>(() => HocPhi.TinhHocPhi(0, false, 'N'));
    }

    [Test]
    public void HP10_DienKhongHopLe_NemNgoaiLe()
    {
        Assert.Throws<ArgumentException>(() => HocPhi.TinhHocPhi(3, false, 'X'));
    }
}
