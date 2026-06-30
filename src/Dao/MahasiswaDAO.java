package Dao;

import Database.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import Model.Mahasiswa;

public class MahasiswaDAO {

    public void insert(Mahasiswa m) {

        try {

            Connection conn = Koneksi.getConnection();

            String sql = "INSERT INTO mahasiswa(nim,nama,prodi) VALUES(?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, m.getNim());
            ps.setString(2, m.getNama());
            ps.setString(3, m.getProdi());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public ArrayList<Mahasiswa> getAll() {

    ArrayList<Mahasiswa> list = new ArrayList<>();

    try {

        Connection conn = Koneksi.getConnection();

        String sql = "SELECT * FROM mahasiswa";

        PreparedStatement ps = conn.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Mahasiswa m = new Mahasiswa();

            m.setNim(rs.getString("nim"));
            m.setNama(rs.getString("nama"));
            m.setProdi(rs.getString("prodi"));

            list.add(m);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

}