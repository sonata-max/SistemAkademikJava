/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;
import Database.Koneksi;
import Model.MataKuliah;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;


/**
 *
 * @author sonat
 */
public class MataKuliahDAO {

    public void insert(MataKuliah mk) {

        try {

            Connection conn = Koneksi.getConnection();

            String sql = "INSERT INTO matakuliah(kodeMK, namaMK, sks) VALUES(?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, mk.getKodeMK());
            ps.setString(2, mk.getNamaMK());
            ps.setInt(3, mk.getSks());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<MataKuliah> getAll() {

        ArrayList<MataKuliah> list = new ArrayList<>();

        try {

            Connection conn = Koneksi.getConnection();

            String sql = "SELECT * FROM matakuliah";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                MataKuliah mk = new MataKuliah();

                mk.setKodeMK(rs.getString("kodeMK"));
                mk.setNamaMK(rs.getString("namaMK"));
                mk.setSks(rs.getInt("sks"));

                list.add(mk);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
