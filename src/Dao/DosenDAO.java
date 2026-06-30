/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

/**
 *
 * @author sonat
 */
import Database.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import Model.Dosen;

public class DosenDAO {

    public void insert(Dosen d) {

        try {

            Connection conn = Koneksi.getConnection();

            String sql = "INSERT INTO dosen VALUES(?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, d.getNidn());
            ps.setString(2, d.getNama());
            ps.setString(3, d.getKeahlian());

            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }
    public void update(Dosen d) {

    try {

        Connection conn = Koneksi.getConnection();

        String sql = "UPDATE dosen SET nama=?, keahlian=? WHERE nidn=?";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, d.getNama());
        ps.setString(2, d.getKeahlian());
        ps.setString(3, d.getNidn());

        ps.executeUpdate();

    } catch (Exception e) {

        e.printStackTrace();

    }

}
    public void delete(String nidn) {

    try {

        Connection conn = Koneksi.getConnection();

        String sql = "DELETE FROM dosen WHERE nidn=?";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, nidn);

        ps.executeUpdate();

    } catch (Exception e) {

        e.printStackTrace();

    }

}
    public ArrayList<Dosen> getAll() {

    ArrayList<Dosen> list = new ArrayList<>();

    try {

        Connection conn = Koneksi.getConnection();

        String sql = "SELECT * FROM dosen";

        PreparedStatement ps = conn.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Dosen d = new Dosen();

            d.setNidn(rs.getString("nidn"));
            d.setNama(rs.getString("nama"));
            d.setKeahlian(rs.getString("keahlian"));

            list.add(d);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
    
}
