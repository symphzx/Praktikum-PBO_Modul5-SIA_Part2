package modul_5.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import modul_5.models.PresensiStaff;
import modul_5.util.Database;

public class StaffRepository {
    private static final Connection conn;

    static {
        conn = Database.connect();
    }

    public double hitungGajiStaff(String nik) {
        String sqlStatus = "SELECT status FROM \"user\" WHERE id = ?";
        String sqlDosen = "SELECT ps.jam, ps.tanggal_presensi_staff, ps.status_presensi_staff, dh.honor_persks, dt.gaji_dosen FROM presensi_staff ps INNER JOIN mata_kuliah_ajar mka ON ps.presensi_id = mka.matkul_ajar_id LEFT JOIN dosen_honorer dh ON mka.nik = dh.nik_dh LEFT JOIN dosen_tetap dt ON mka.nik = dt.nik_dt WHERE mka.nik = ?";
        String sqlKaryawan = "SELECT ps.jam, ps.tanggal_presensi_staff, ps.status_presensi_staff, k.gaji_karyawan FROM presensi_staff ps INNER JOIN karyawan k ON ps.presensi_id = k.nik_karyawan WHERE k.nik_karyawan = ?";
        double gaji = 0;
        String status = "";
        List<PresensiStaff> listPresensiStaff = new ArrayList<>();
        try {
            PreparedStatement pstmtStatus = conn.prepareStatement(sqlStatus);
            pstmtStatus.setString(1, nik);
            ResultSet rsStatus = pstmtStatus.executeQuery();
            if (rsStatus.next()) {
                status = rsStatus.getString("status");
            }
            if (status == null) {
                System.out.println("Staff dengan NIK " + nik + " tidak ditemukan.");
                return 0;
            }
            PreparedStatement pstmt;
            if (status.equalsIgnoreCase("Dosen Tetap") || status.equalsIgnoreCase("Dosen Honorer")) {
                pstmt = conn.prepareStatement(sqlDosen);
            } else {
                pstmt = conn.prepareStatement(sqlKaryawan);
            }
            pstmt.setString(1, nik);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                PresensiStaff presensiStaff = new PresensiStaff(rs.getInt("jam"), rs.getString("tanggal_presensi_staff"), rs.getInt("status_presensi_staff"));
                listPresensiStaff.add(presensiStaff);
                double unit = 0;
                for (PresensiStaff p : listPresensiStaff) {
                    if (p.getStatus() == 1) {
                        unit++;
                    }
                }
                if (status.equalsIgnoreCase("Dosen Tetap")) {
                    gaji = rs.getDouble("gaji_dosen") + (unit * 25000);
                } else if (status.equalsIgnoreCase("Dosen Honorer")) {
                    gaji = unit * rs.getDouble("honor_persks");
                } else {
                    gaji = (unit / 22) * rs.getDouble("gaji_karyawan");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return gaji;
    }
}
