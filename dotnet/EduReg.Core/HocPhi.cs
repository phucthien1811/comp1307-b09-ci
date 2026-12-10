namespace EduReg.Core;

/// <summary>
/// R06 – Học phí tạm tính = số tín chỉ × 500.000 đ × hệ số
/// (1,2 với học phần thực hành, 1,0 với lý thuyết).
/// Miễn giảm: diện A miễn 100%, diện B giảm 50%, diện C giảm 30%, 'N' không thuộc diện nào.
/// Học phần học lại không được miễn giảm.
/// </summary>
public static class HocPhi
{
    public const decimal DonGia = 500_000m;

    public static decimal TinhHocPhi(int soTinChi, bool thucHanh, char dien, bool hocLai = false)
    {
        if (soTinChi <= 0)
            throw new ArgumentOutOfRangeException(nameof(soTinChi), "Số tín chỉ phải dương");
        if (dien != 'A' && dien != 'B' && dien != 'C' && dien != 'N')
            throw new ArgumentException("Diện miễn giảm không hợp lệ", nameof(dien));

        decimal hocPhi = soTinChi * DonGia;
        if (thucHanh)
            hocPhi *= 1.2m;

        if (hocLai)
            return hocPhi;                 // học lại: không miễn giảm

        if (dien == 'A')
            return 0m;                     // miễn 100%
        if (dien == 'B')
            return hocPhi * 0.5m;          // giảm 50%
        if (dien == 'C')
            return hocPhi * 0.7m;          // giảm 30%
        return hocPhi;                     // 'N'
    }
}
