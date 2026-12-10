using EduReg.Core;

namespace EduReg.Tests;

/// <summary>Bài 9.4 – TinhDiemTB: kiểm thử vòng lặp (0, 1, 2, nhiều phần tử), mảng lệch độ dài, so sánh double có dung sai.</summary>
[TestFixture]
public class DiemTBTests
{
    private const double SaiSo = 1e-9;

    [Test]
    public void VongLap0Lan_MangRong_Tra0()
    {
        // Arrange
        double[] diem = [];
        int[] tinChi = [];
        // Act
        double kq = DiemTB.TinhDiemTB(diem, tinChi);
        // Assert
        Assert.That(kq, Is.EqualTo(0).Within(SaiSo));
    }

    [Test]
    public void VongLap1Lan_MotMon_TraChinhDiemDo()
    {
        double kq = DiemTB.TinhDiemTB([7.5], [3]);
        Assert.That(kq, Is.EqualTo(7.5).Within(SaiSo));                 // 7,5 × 3 / 3
    }

    [Test]
    public void VongLap2Lan_HaiMon_CoTrongSo()
    {
        double kq = DiemTB.TinhDiemTB([8.0, 6.0], [3, 1]);
        Assert.That(kq, Is.EqualTo(7.5).Within(SaiSo));                 // (24 + 6) / 4
    }

    [Test]
    public void VongLapNhieuLan_NamMon()
    {
        double kq = DiemTB.TinhDiemTB([8.5, 7.0, 9.0, 6.5, 5.0], [3, 2, 4, 2, 1]);
        Assert.That(kq, Is.EqualTo(7.79).Within(SaiSo));                // 93,5 / 12 = 7,7916… → 7,79
    }

    [Test]
    public void LamTron2ChuSo_LenTren()
    {
        double kq = DiemTB.TinhDiemTB([8.33, 7.0], [3, 2]);
        Assert.That(kq, Is.EqualTo(7.8).Within(SaiSo));                 // 38,99 / 5 = 7,798 → 7,80
    }

    [Test]
    public void TongTinChiBang0_Tra0()
    {
        double kq = DiemTB.TinhDiemTB([9.0], [0]);
        Assert.That(kq, Is.EqualTo(0).Within(SaiSo));
    }

    [TestCase(2, 1)]
    [TestCase(1, 3)]
    public void HaiMangKhacDoDai_NemArgumentException(int soDiem, int soTinChi)
    {
        double[] diem = Enumerable.Repeat(8.0, soDiem).ToArray();
        int[] tinChi = Enumerable.Repeat(3, soTinChi).ToArray();
        Assert.Throws<ArgumentException>(() => DiemTB.TinhDiemTB(diem, tinChi));
    }

    [Test]
    public void MangNull_NemArgumentNullException()
    {
        Assert.Throws<ArgumentNullException>(() => DiemTB.TinhDiemTB(null!, [3]));
    }
}
