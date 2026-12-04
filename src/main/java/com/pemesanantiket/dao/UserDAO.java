package com.pemesanantiket.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.pemesanantiket.config.Koneksi;
import com.pemesanantiket.model.Users;

public class UserDAO {
  public Users Login(String username, String password) {
    String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

    try (
        Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {

      ps.setString(1, username);
      ps.setString(2, password);

      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
          return new Users(rs.getInt("id_user"), rs.getString("username"), rs.getString("role"));
        }
      }
    } catch (Exception e) {
      System.out.println("Error DAO" + e.getMessage());
    }
    return null;
  }

  public boolean register(String username, String password, String nama, String noTelp, String alamat) {

    Connection conn = null;

    String sqlUSer = "INSERT INTO users (username, password, role) VALUES (?, ?, 'pelanggan')";
    String sqlPelanggan = "INSERT INTO pelanggan (id_user, nama, no_telp, alamat) VALUES (?, ?, ?, ?)";

    try {
      conn = Koneksi.getConnection();
      conn.setAutoCommit(false);
      PreparedStatement psUser = conn.prepareStatement(sqlUSer, PreparedStatement.RETURN_GENERATED_KEYS);

      psUser.setString(1, username);
      psUser.setString(2, password);
      psUser.executeUpdate();

      int idUserBaru = 0;
      ResultSet rs = psUser.getGeneratedKeys();
      if (rs.next()) {
        idUserBaru = rs.getInt(1);
      }

      PreparedStatement psPelanggan = conn.prepareStatement(sqlPelanggan);
      psPelanggan.setInt(1, idUserBaru);
      psPelanggan.setString(2, nama);
      psPelanggan.setString(3, noTelp);
      psPelanggan.setString(4, alamat);
      psPelanggan.executeUpdate();

      conn.commit();
      return true;
    } catch (Exception e) {
      if (conn != null) {
        try {
          conn.rollback();
        } catch (Exception ex) {
        }
      }
      System.out.println("Gagal Registrasi: " + e.getMessage());
      return false;
    } finally {
      if (conn != null) {
        try {
          conn.setAutoCommit(true);
          conn.close();
        } catch (Exception ex) {
        }
      }
    }
  }
}