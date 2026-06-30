package Dao;
import Database.Koneksi;
import Model.KRS;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import Model.Mahasiswa;
import Model.MataKuliah;
import Model.Dosen;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sonat
 */
public class KRSDAO {
    public void insert(KRS k) {

        try {

            Connection conn = Koneksi.getConnection();

            String sql = "INSERT INTO krs(nim,kodeMK,nidn,semester,nilai) VALUES(?,?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, k.getMahasiswa().getNim());
            ps.setString(2, k.getMataKuliah().getKodeMK());
            ps.setString(3, k.getDosen().getNidn());
            ps.setInt(4, k.getSemester());
            ps.setDouble(5, Double.parseDouble(k.getNilai()));

            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }
    public ArrayList<KRS> getAll() {

    ArrayList<KRS> list = new ArrayList<>();

    try {

        Connection conn = Koneksi.getConnection();

        String sql = "SELECT k.*, "
                + "m.nama AS namaMahasiswa, "
                + "mk.namaMK, "
                + "d.nama AS namaDosen "
                + "FROM krs k "
                + "JOIN mahasiswa m ON k.nim=m.nim "
                + "JOIN matakuliah mk ON k.kodeMK=mk.kodeMK "
                + "JOIN dosen d ON k.nidn=d.nidn";

        PreparedStatement ps = conn.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Mahasiswa m = new Mahasiswa();
            m.setNim(rs.getString("nim"));
            m.setNama(rs.getString("namaMahasiswa"));

            MataKuliah mk = new MataKuliah();
            mk.setKodeMK(rs.getString("kodeMK"));
            mk.setNamaMK(rs.getString("namaMK"));

            Dosen d = new Dosen();
            d.setNidn(rs.getString("nidn"));
            d.setNama(rs.getString("namaDosen"));

            KRS k = new KRS();

            k.setMahasiswa(m);
            k.setMataKuliah(mk);
            k.setDosen(d);
            k.setSemester(rs.getInt("semester"));
            k.setNilai(String.valueOf(rs.getDouble("nilai")));

            list.add(k);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
}
