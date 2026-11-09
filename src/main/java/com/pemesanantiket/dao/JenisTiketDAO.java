package com.pemesanantiket.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.pemesanantiket.config.Koneksi;
import com.pemesanantiket.model.JenisTiket;

public class JenisTiketDAO {
  public List<JenisTiket> getAllJenisTiket() {
    List<JenisTiket> jenisTiketList = new ArrayList<>();
    String sql = "SELECT * FROM jenis_tiket";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ResultSet rs = ps.executeQuery();

      while (rs.next()) {
        JenisTiket jenisTiket = new JenisTiket(
            rs.getInt("id_tiket"),
            rs.getString("nama_jenis"),
            rs.getString("fasilitas"),
            rs.getDouble("faktor_harga"));
        jenisTiketList.add(jenisTiket);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return jenisTiketList;
  }

  public void insertJenisTiket(JenisTiket jenisTiket) {
    String sql = "INSERT INTO jenis_tiket (nama_jenis, fasilitas, faktor_harga) VALUES (?, ?, ?)";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setString(1, jenisTiket.getNamaJenis());
      ps.setString(2, jenisTiket.getFasilitas());
      ps.setDouble(3, jenisTiket.getFaktorHarga());

      ps.executeUpdate();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void updateJenisTiket(JenisTiket jenisTiket) {
    String sql = "UPDATE jenis_tiket SET nama_jenis = ?, fasilitas = ?, faktor_harga = ? WHERE id_tiket = ?";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setString(1, jenisTiket.getNamaJenis());
      ps.setString(2, jenisTiket.getFasilitas());
      ps.setDouble(3, jenisTiket.getFaktorHarga());
      ps.setInt(4, jenisTiket.getIdTiket());

      ps.executeUpdate();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void deleteJenisTiket(int idTiket) {
    String sql = "DELETE FROM jenis_tiket WHERE id_tiket = ?";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, idTiket);
      ps.executeUpdate();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public List<JenisTiket> searchJenisTiket(String keyword) {
    List<JenisTiket> jenisTiketList = new ArrayList<>();
    String sql = "SELECT * FROM jenis_tiket WHERE nama_jenis LIKE ?";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setString(1, "%" + keyword + "%");
      ResultSet rs = ps.executeQuery();

      while (rs.next()) {
        JenisTiket jenisTiket = new JenisTiket(
            rs.getInt("id_tiket"),
            rs.getString("nama_jenis"),
            rs.getString("fasilitas"),
            rs.getDouble("faktor_harga"));
        jenisTiketList.add(jenisTiket);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return jenisTiketList;
  }
}
