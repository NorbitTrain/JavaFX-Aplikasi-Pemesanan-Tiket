package com.pemesanantiket.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.pemesanantiket.model.Pelanggan;
import com.pemesanantiket.config.Koneksi;
import java.util.ArrayList;
import java.util.List;

public class PelangganDAO implements Dao<Pelanggan, Integer> {

  @Override
  public Pelanggan ambilById(Integer idUser) {
    String sql = "SELECT * FROM pelanggan WHERE id_user = ?";
    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, idUser);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
          return new Pelanggan(
              rs.getInt("id_pelanggan"),
              rs.getInt("id_user"),
              rs.getString("nama"),
              rs.getString("no_telp"),
              rs.getString("alamat"));
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return null;
  }

  @Override
  public List<Pelanggan> ambilSemua() {
    List<Pelanggan> pelangganList = new ArrayList<>();
    String sql = "SELECT * FROM pelanggan";
    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          Pelanggan pelanggan = new Pelanggan(
              rs.getInt("id_pelanggan"),
              rs.getInt("id_user"),
              rs.getString("nama"),
              rs.getString("no_telp"),
              rs.getString("alamat"));
          pelangganList.add(pelanggan);
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return pelangganList;
  }

  @Override
  public void save(Pelanggan pelanggan) {
    insertPelanggan(pelanggan);
  }

  @Override
  public void update(Pelanggan pelanggan) {
    updatePelanggan(pelanggan);
  }

  @Override
  public void delete(Integer id) {
    deletePelanggan(id);
  }

  public boolean insertPelanggan(Pelanggan pelanggan) {
    String sql = "INSERT INTO pelanggan (id_user, nama, no_telp, alamat) VALUES (?, ?, ?, ?)";
    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, pelanggan.getIdUser());
      ps.setString(2, pelanggan.getNama());
      ps.setString(3, pelanggan.getNoTelp());
      ps.setString(4, pelanggan.getAlamat());
      int rowsAffected = ps.executeUpdate();
      return rowsAffected > 0;
    } catch (Exception e) {
      e.printStackTrace();
    }
    return false;
  }

  public boolean updatePelanggan(Pelanggan pelanggan) {
    String sql = "UPDATE pelanggan SET nama = ?, no_telp = ?, alamat = ? WHERE id_pelanggan = ?";
    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setString(1, pelanggan.getNama());
      ps.setString(2, pelanggan.getNoTelp());
      ps.setString(3, pelanggan.getAlamat());
      ps.setInt(4, pelanggan.getIdPelanggan());
      int rowsAffected = ps.executeUpdate();
      return rowsAffected > 0;
    } catch (Exception e) {
      e.printStackTrace();
    }
    return false;
  }

  public boolean deletePelanggan(int idPelanggan) {
    String sql = "DELETE FROM pelanggan WHERE id_pelanggan = ?";
    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, idPelanggan);
      int rowsAffected = ps.executeUpdate();
      return rowsAffected > 0;
    } catch (Exception e) {
      e.printStackTrace();
    }
    return false;
  }

  public List<Pelanggan> searchPelangganByName(String name) {
    List<Pelanggan> pelangganList = new ArrayList<>();
    String sql = "SELECT * FROM pelanggan WHERE nama LIKE ?";
    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setString(1, "%" + name + "%");
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          Pelanggan pelanggan = new Pelanggan(
              rs.getInt("id_pelanggan"),
              rs.getInt("id_user"),
              rs.getString("nama"),
              rs.getString("no_telp"),
              rs.getString("alamat"));
          pelangganList.add(pelanggan);
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return pelangganList;
  }
}
