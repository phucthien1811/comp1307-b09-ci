using System.Globalization;
using EduReg.Core;

namespace EduReg.Tests;

/// <summary>TH 9.2 – 20 bộ dữ liệu học phí đọc từ hoc-phi.csv bằng [TestCaseSource] (mong đợi tính tay theo R06).</summary>
[TestFixture]
public class HocPhiCsvTests
{
    public static IEnumerable<TestCaseData> DuLieu()
    {
        string tep = Path.Combine(TestContext.CurrentContext.TestDirectory, "hoc-phi.csv");
        int dong = 0;
        foreach (string line in File.ReadLines(tep).Skip(1))   // bỏ dòng tiêu đề
        {
            if (string.IsNullOrWhiteSpace(line)) continue;
            dong++;
            string[] c = line.Split(',');
            int soTinChi = int.Parse(c[0], CultureInfo.InvariantCulture);
            bool thucHanh = bool.Parse(c[1]);
            char dien = c[2].Trim()[0];
            bool hocLai = bool.Parse(c[3]);
            decimal mongDoi = decimal.Parse(c[4], CultureInfo.InvariantCulture);
            yield return new TestCaseData(soTinChi, thucHanh, dien, hocLai, mongDoi)
                .SetName($"CSV{dong:00}_{soTinChi}TC_{(thucHanh ? "TH" : "LT")}_Dien{dien}{(hocLai ? "_HocLai" : "")}");
        }
    }

    [TestCaseSource(nameof(DuLieu))]
    public void TinhHocPhi_TheoTepCsv(int soTinChi, bool thucHanh, char dien, bool hocLai, decimal mongDoi)
    {
        decimal thucTe = HocPhi.TinhHocPhi(soTinChi, thucHanh, dien, hocLai);
        Assert.That(thucTe, Is.EqualTo(mongDoi));
    }
}
