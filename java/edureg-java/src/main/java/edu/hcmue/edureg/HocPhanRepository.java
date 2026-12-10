// HocPhanRepository.java – giao diện truy cập dữ liệu (cài đặt thật dùng CSDL)
package edu.hcmue.edureg;

public interface HocPhanRepository {
    int tongTinChiDaDangKy(String mssv);
    int soTinChi(String maHocPhan);
}
