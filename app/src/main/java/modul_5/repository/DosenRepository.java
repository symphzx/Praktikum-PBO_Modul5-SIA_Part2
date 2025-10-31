package modul_5.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import modul_5.models.MataKuliah;
import modul_5.models.MatkulAjar;
import modul_5.models.PresensiStaff;
import modul_5.util.Database;

public class DosenRepository {
    private static final Connection conn;

    static {
        conn = Database.connect();
    }

    public String getJamMatkulAjar(String nik){
        String sql = "SELECT mk.nama_mk, mk.sks, ps.jam, ps.tanggal_presensi_staff, ps.status_presensi_staff, ps.presensi_id, mka.kode_mk FROM presensi_staff ps INNER JOIN mata_kuliah_ajar mka ON ps.presensi_id = mka.matkul_ajar_id INNER JOIN mata_kuliah mk ON mka.kode_mk = mk.kode_mk WHERE mka.nik = ?";
        List<MatkulAjar> mkList = new ArrayList<>();
        MatkulAjar mkAjar = null;
        String output = "";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nik);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                PresensiStaff presensiStaff = new PresensiStaff(rs.getInt("jam"), rs.getString("tanggal_presensi_staff"), rs.getInt("status_presensi_staff"));
                MataKuliah mk = new MataKuliah(rs.getString("kode_mk"), rs.getInt("sks"), rs.getString("nama_mk"));
                if (rs.getInt("status_presensi_staff") == 1) {
                    if (mkAjar == null || !mkAjar.getMatkul().getKode().equalsIgnoreCase(rs.getString("kode_mk"))) {
                        mkAjar = new MatkulAjar(mk);
                        mkAjar.addListPresensiStaff(presensiStaff);
                        mkList.add(mkAjar);
                    } else {
                        mkAjar.addListPresensiStaff(presensiStaff);
                    }
                }
            }

            for (MatkulAjar mkDiajar : mkList) {
                int totalJam = 0;
                for (PresensiStaff p : mkDiajar.getListPresensiStaff()) {
                    totalJam += p.getJam();
                }
                output += "Total jam untuk matkul " + mkDiajar.getMatkul().getNama() + " = " + totalJam + " jam\n";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return output;
    }
}
