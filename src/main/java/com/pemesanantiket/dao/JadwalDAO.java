package com.pemesanantiket.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.pemesanantiket.config.Koneksi;
import com.pemesanantiket.model.Jadwal;

public class JadwalDAO {
  public List<Jadwal> getAllJadwal() {
    List<Jadwal> listJadwal = new ArrayList<>();

    String sql = "SELECT * FROM jadwal";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {

      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          Jadwal jadwal = new Jadwal(
            rs.getInt("id_jadwal"), 
            rs.getString("nama_event"), 
            rs.getString("lokasi_event"),
            rs.getString("tanggal"), 
            rs.getString("jam"), 
            rs.getInt("kapasitas"), 
            rs.getDouble("harga_dasar"));
          listJadwal.add(jadwal);
        }
      }
    } catch (Exception e) {
      System.out.println("Error DAO Jadwal: " + e.getMessage());
    }
    return listJadwal;
  }

  public void insertJadwal(Jadwal jadwal) {
    String sql = "INSERT INTO jadwal (nama_event, lokasi_event, tanggal, jam, kapasitas, harga_dasar) VALUES (?, ?, ?, ?, ?, ?)";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setString(1, jadwal.getNamaEvent());
      ps.setString(2, jadwal.getLokasiEvent());
      ps.setString(3, jadwal.getTanggal());
      ps.setString(4, jadwal.getJam());
      ps.setInt(5, jadwal.getKapasitas());
      ps.setDouble(6, jadwal.getHargaDasar());

      ps.executeUpdate();
    } catch (Exception e) {
      System.out.println("Error DAO Insert Jadwal: " + e.getMessage());
    }
  }

  public void updateJadwal(Jadwal jadwal) {
    String sql = "UPDATE jadwal SET nama_event = ?, lokasi_event = ?, tanggal = ?, jam = ?, kapasitas = ?, harga_dasar = ? WHERE id_jadwal = ?";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setString(1, jadwal.getNamaEvent());
      ps.setString(2, jadwal.getLokasiEvent());
      ps.setString(3, jadwal.getTanggal());
      ps.setString(4, jadwal.getJam());
      ps.setInt(5, jadwal.getKapasitas());
      ps.setDouble(6, jadwal.getHargaDasar());
      ps.setInt(7, jadwal.getIdJadwal());

      ps.executeUpdate();
    } catch (Exception e) {
      System.out.println("Error DAO Update Jadwal: " + e.getMessage());
    }
  }

  public void deleteJadwal(int idJadwal) {
    String sql = "DELETE FROM jadwal WHERE id_jadwal = ?";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, idJadwal);
      ps.executeUpdate();
    } catch (Exception e) {
      System.out.println("Error DAO Delete Jadwal: " + e.getMessage());
    }
  }

  public List<Jadwal> searchJadwal(String keyword) {
    List<Jadwal> listJadwal = new ArrayList<>();
    String sql = "SELECT * FROM jadwal WHERE nama_event LIKE ? OR lokasi_event LIKE ? OR tanggal LIKE ? OR jam LIKE ?";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setString(1, "%" + keyword + "%");
      ps.setString(2, "%" + keyword + "%");
      ps.setString(3, "%" + keyword + "%");
      ps.setString(4, "%" + keyword + "%");
      ResultSet rs = ps.executeQuery();

      while (rs.next()) {
        Jadwal jadwal = new Jadwal(rs.getInt("id_jadwal"), rs.getString("nama_event"), rs.getString("lokasi_event"),
            rs.getString("tanggal"), rs.getString("jam"), rs.getInt("kapasitas"), rs.getDouble("harga_dasar"));
        listJadwal.add(jadwal);
      }
    } catch (Exception e) {
      System.out.println("Error DAO Search Jadwal: " + e.getMessage());
    }
    return listJadwal;
  }
}
