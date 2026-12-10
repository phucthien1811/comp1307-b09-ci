namespace EduReg.Core;

/// <summary>Điểm trung bình có trọng số theo tín chỉ, làm tròn 2 chữ số; mảng rỗng trả 0.</summary>
public static class DiemTB
{
    public static double TinhDiemTB(double[] diem, int[] tinChi)
    {
        ArgumentNullException.ThrowIfNull(diem);
        ArgumentNullException.ThrowIfNull(tinChi);
        if (diem.Length != tinChi.Length)
            throw new ArgumentException("Hai mảng điểm và tín chỉ phải cùng độ dài");

        double tong = 0;
        int tongTC = 0;
        for (int i = 0; i < diem.Length; i++)
        {
            tong += diem[i] * tinChi[i];
            tongTC += tinChi[i];
        }
        if (tongTC == 0)
            return 0;
        return Math.Round(tong / tongTC, 2, MidpointRounding.AwayFromZero);
    }
}
