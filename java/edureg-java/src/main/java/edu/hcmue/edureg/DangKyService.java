// DangKyService.java
package edu.hcmue.edureg;

public class DangKyService {
    public static final int TIN_CHI_TOI_DA = 25;
    private final HocPhanRepository repo;

    public DangKyService(HocPhanRepository repo) {
        this.repo = repo;
    }

    public boolean coTheDangKy(String mssv, String maHocPhan) {
        int tongSauDangKy = repo.tongTinChiDaDangKy(mssv) + repo.soTinChi(maHocPhan);
        return tongSauDangKy <= TIN_CHI_TOI_DA;
    }
}
