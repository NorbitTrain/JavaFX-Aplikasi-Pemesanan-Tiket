package com.pemesanantiket.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.pemesanantiket.config.Koneksi;
import com.pemesanantiket.model.Jadwal;

public class JadwalDAO implements Dao<Jadwal, Integer> {

  @Override
  public List<Jadwal> ambilSemua() {
    return getAllJadwal();
  }

  @Override
  public Jadwal ambilById(Integer id) {
    return null;
  }

  @Override
  public void save(Jadwal jadwal) {
    String sql = "INSERT INTO jadwal (nama_event, lokasi_event, tanggal, jam, harga_dasar, foto) VALUES (?, ?, ?, ?, ?, ?)";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setString(1, jadwal.getNamaEvent());
      ps.setString(2, jadwal.getLokasiEvent());
      ps.setString(3, jadwal.getTanggal());
      ps.setString(4, jadwal.getJam());
      ps.setDouble(5, jadwal.getHargaDasar());
      ps.setString(6, jadwal.getFoto());

      ps.executeUpdate();
    } catch (Exception e) {
      System.out.println("Error DAO Insert Jadwal: " + e.getMessage());
    }
  }

  @Override
  public void update(Jadwal jadwal) {
    String sql = "UPDATE jadwal SET nama_event = ?, lokasi_event = ?, tanggal = ?, jam = ?, harga_dasar = ?, foto = ? WHERE id_jadwal = ?";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setString(1, jadwal.getNamaEvent());
      ps.setString(2, jadwal.getLokasiEvent());
      ps.setString(3, jadwal.getTanggal());
      ps.setString(4, jadwal.getJam());
      ps.setDouble(5, jadwal.getHargaDasar());
      ps.setString(6, jadwal.getFoto());
      ps.setInt(7, jadwal.getIdJadwal());

      ps.executeUpdate();
    } catch (Exception e) {
      System.out.println("Error DAO Update Jadwal: " + e.getMessage());
    }
  }

  @Override
  public void delete(Integer id) {
    deleteJadwal(id);
  }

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
              rs.getDouble("harga_dasar"),
              rs.getString("foto"));
          listJadwal.add(jadwal);
        }
      }
    } catch (Exception e) {
      System.out.println("Error DAO Jadwal: " + e.getMessage());
    }
    return listJadwal;
  }

  public boolean deleteJadwal(int idJadwal) {
    String sqlCek = "SELECT COUNT(*) FROM detail_pemesanan WHERE id_jadwal = ?";
    String sqlHapusAnak = "DELETE FROM jadwal_tiket WHERE id_jadwal = ?";
    String sqlHapusInduk = "DELETE FROM jadwal WHERE id_jadwal = ?";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement psCek = conn.prepareStatement(sqlCek);
        PreparedStatement psAnak = conn.prepareStatement(sqlHapusAnak);
        PreparedStatement psInduk = conn.prepareStatement(sqlHapusInduk)) {

      psCek.setInt(1, idJadwal);
      try (ResultSet rs = psCek.executeQuery()) {
        if (rs.next() && rs.getInt(1) > 0) {
          return false;
        }
      }

      conn.setAutoCommit(false);

      psAnak.setInt(1, idJadwal);
      psAnak.executeUpdate();

      psInduk.setInt(1, idJadwal);
      int affected = psInduk.executeUpdate();

      conn.commit();
      return affected > 0;

    } catch (Exception e) {
      e.printStackTrace();
      return false;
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
        Jadwal jadwal = new Jadwal(
            rs.getInt("id_jadwal"),
            rs.getString("nama_event"),
            rs.getString("lokasi_event"),
            rs.getString("tanggal"),
            rs.getString("jam"),
            rs.getDouble("harga_dasar"),
            rs.getString("foto"));
        listJadwal.add(jadwal);
      }
    } catch (Exception e) {
      System.out.println("Error DAO Search Jadwal: " + e.getMessage());
    }
    return listJadwal;
  }
}
