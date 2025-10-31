package modul_5.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import modul_5.models.DosenHonorer;
import modul_5.models.DosenTetap;
import modul_5.models.Karyawan;
import modul_5.models.Mahasiswa;
import modul_5.models.User;
import modul_5.util.Database;

public class UserRepository {
    private static final Connection conn;

    static {
        conn = Database.connect();
    }

    public List<User> findUserByName(String name) {
        String sql = "SELECT u.*, m.*, dt.*, dh.*, kr.* FROM \"user\" u LEFT JOIN mahasiswa m ON u.id = m.nim LEFT JOIN dosen_tetap dt ON u.id = dt.nik_dt LEFT JOIN dosen_honorer dh ON u.id = dh.nik_dh LEFT JOIN karyawan kr ON u.id = kr.nik_karyawan WHERE u.nama LIKE ?";
        List<User> users = new ArrayList<>();
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%" + name + "%");
            ResultSet rs = pstmt.executeQuery();
            while(rs.next()){
                if (rs.getString("status").equalsIgnoreCase("Mahasiswa")) {
                    users.add(new Mahasiswa(rs.getString("nim"), rs.getString("kode_jurusan"), rs.getString("nama"), rs.getString("tempat_lahir"), rs.getString("tanggal_lahir"), rs.getString("alamat"), rs.getString("telepon")));
                }
                else if (rs.getString("status").equalsIgnoreCase("Dosen Tetap")) {
                    users.add(new DosenTetap(rs.getDouble("gaji_dosen"), rs.getString("departemen_dt"), rs.getString("nik_dt"), rs.getString("nama"), rs.getString("alamat"), rs.getString("tempat_lahir"), rs.getString("tanggal_lahir"), rs.getString("telepon")));
                }
                else if (rs.getString("status").equalsIgnoreCase("Dosen Honorer")) {
                    users.add(new DosenHonorer(rs.getDouble("honor_persks"), rs.getString("departemen_dh"), rs.getString("nik_dh"), rs.getString("nama"), rs.getString("alamat"), rs.getString("tempat_lahir"), rs.getString("tanggal_lahir"), rs.getString("telepon")));
                }else{
                    users.add(new Karyawan(rs.getDouble("gaji_karyawan"), rs.getString("nik_karyawan"), rs.getString("nama"), rs.getString("alamat"), rs.getString("tempat_lahir"), rs.getString("tanggal_lahir"), rs.getString("telepon")));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return users;
    }
}
