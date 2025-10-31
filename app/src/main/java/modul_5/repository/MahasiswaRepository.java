package modul_5.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import modul_5.models.MataKuliah;
import modul_5.models.MatkulAmbil;
import modul_5.models.Presensi;
import modul_5.util.Database;

public class MahasiswaRepository {
    private static final Connection conn;

    static {
        conn = Database.connect();
    }

    // Hitung Nilai Akhir Mahasiswa Doktor
    public double hitungNA(String nim) {
        String sql = "SELECT nilai_sidang1, nilai_sidang2, nilai_sidang3 FROM mahasiswa_doktor WHERE nim = ?";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nim);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                double na = (rs.getDouble("nilai_sidang1") + rs.getDouble("nilai_sidang2")
                        + rs.getDouble("nilai_sidang3")) / 3;
                return na;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Hitung Nilai Akhir Per Mahasiswa
    public double hitungNA(String nim, String kodeMK) {
        String sql = "SELECT nilai1, nilai2, nilai3 FROM mata_kuliah_ambil WHERE nim = ? AND kode_mk = ?";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nim);
            pstmt.setString(2, kodeMK);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                double na = (rs.getDouble("nilai1") + rs.getDouble("nilai2") + rs.getDouble("nilai3")) / 3;
                return na;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Hitung Jumlah Mahasiswa Yang Tidak Lulus Mata Kuliah
    public String hitungNA(String kodeMK, boolean isRataRataMhs) {
        String sql = "SELECT mka.nilai1, mka.nilai2, mka.nilai3, mk.nama_mk FROM mata_kuliah_ambil mka INNER JOIN mata_kuliah mk ON mka.kode_mk = mk.kode_mk WHERE mka.kode_mk = ?";
        int tidakLulus = 0;
        int jumlahMhs = 0;
        double na = 0;
        String namaMK = "";
        String output = "";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, kodeMK);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                namaMK = rs.getString("nama_mk");
                na = 0;
                na = (rs.getDouble("nilai1") + rs.getDouble("nilai2") + rs.getDouble("nilai3")) / 3;
                if (na < 56) {
                    tidakLulus++;
                }
                jumlahMhs++;
            }
            if (na != 0) {
                output += tidakLulus + " dari " + jumlahMhs + " mahasiswa tidak lulus mata kuliah " + namaMK;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return output;
    }

    public double hitungNR(String kodeMK) {
        String sql = "SELECT nilai1, nilai2, nilai3 FROM mata_kuliah_ambil WHERE kode_mk = ?";
        double nr = 0;
        int i = 0;
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, kodeMK);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                i++;
                nr += (rs.getDouble("nilai1") + rs.getDouble("nilai2") + rs.getDouble("nilai3")) / 3;
            }
            if (i == 0) {
                return 0;
            }else{
                nr = nr / i;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return nr;
    }

    public List<MatkulAmbil> findMatkulAmbil(String nim) {
        String sql = "SELECT mka.kode_mk, mka.nilai1, mka.nilai2, mka.nilai3, mk.sks, mk.nama_mk, p.tanggal_presensi, p.status_presensi FROM mata_kuliah_ambil mka INNER JOIN mata_kuliah mk ON mka.kode_mk = mk.kode_mk LEFT JOIN presensi p ON mka.nim = p.nim AND mka.kode_mk = p.kode_mk WHERE mka.nim = ?";
        List<MatkulAmbil> mkList = new ArrayList<>();
        MatkulAmbil mkAmbil = null;
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nim);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Presensi presensi = new Presensi(rs.getString("tanggal_presensi"), rs.getInt("status_presensi"));
                MataKuliah mk = new MataKuliah(rs.getString("kode_mk"), rs.getInt("sks"), rs.getString("nama_mk"));
                if (mkAmbil == null || !mkAmbil.getMatkul().getKode().equalsIgnoreCase(rs.getString("kode_mk"))) {
                    // mkList.add(new MatkulAmbil(mk));
                    mkAmbil = new MatkulAmbil(mk);
                    mkAmbil.addListPresensi(presensi);
                    mkList.add(mkAmbil);
                    mkAmbil.setNilai(rs.getInt("nilai1"));
                    mkAmbil.setNilai2(rs.getInt("nilai2"));
                    mkAmbil.setNilai3(rs.getInt("nilai3"));
                } else {
                    mkAmbil.addListPresensi(presensi);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return mkList;
    }
}
