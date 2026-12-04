package com.pemesanantiket.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.pemesanantiket.config.Koneksi;
import com.pemesanantiket.model.TiketPelanggan;

public class DetailPemesananDAO {
  public List<TiketPelanggan> getTiketByPelanggan(int idPelanggan) {
    List<TiketPelanggan> tiketPelanggan = new ArrayList<>();
    String sql = """
        SELECT p.id_pemesanan, dp.id_detail,
               j.nama_event, j.lokasi_event, j.tanggal, j.jam, j.foto,
               jt.nama_jenis, jt.fasilitas,
               dp.jumlah, dp.subtotal,
               p.tanggal_pesan, p.status
        FROM detail_pemesanan dp
        JOIN pemesanan p ON dp.id_pemesanan = p.id_pemesanan
        JOIN jadwal j ON dp.id_jadwal = j.id_jadwal
        JOIN jenis_tiket jt ON dp.id_tiket = jt.id_tiket
        WHERE p.id_pelanggan = ? AND p.status = 'Lunas'
        ORDER BY p.id_pemesanan DESC
        """;

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, idPelanggan);

      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          TiketPelanggan tiket = new TiketPelanggan(
              rs.getInt("id_pemesanan"),
              rs.getInt("id_detail"),
              rs.getString("nama_event"),
              rs.getString("lokasi_event"),
              rs.getString("tanggal"),
              rs.getString("jam"),
              rs.getString("foto"),
              rs.getString("nama_jenis"),
              rs.getString("fasilitas"),
              rs.getInt("jumlah"),
              rs.getDouble("subtotal"),
              rs.getString("tanggal_pesan"),
              rs.getString("status"));
          tiketPelanggan.add(tiket);
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return tiketPelanggan;
  }

  public List<TiketPelanggan> getTiketByIdPemesanan(int idPemesanan) {
    List<TiketPelanggan> tiketPelanggan = new ArrayList<>();
    String sql = """
        SELECT p.id_pemesanan, dp.id_detail,
               j.nama_event, j.lokasi_event, j.tanggal, j.jam, j.foto,
               jt.nama_jenis, jt.fasilitas,
               dp.jumlah, dp.subtotal,
               p.tanggal_pesan, p.status
        FROM detail_pemesanan dp
        JOIN pemesanan p ON dp.id_pemesanan = p.id_pemesanan
        JOIN jadwal j ON dp.id_jadwal = j.id_jadwal
        JOIN jenis_tiket jt ON dp.id_tiket = jt.id_tiket
        WHERE p.id_pemesanan = ?
        """;

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, idPemesanan);

      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          TiketPelanggan tiket = new TiketPelanggan(
              rs.getInt("id_pemesanan"),
              rs.getInt("id_detail"),
              rs.getString("nama_event"),
              rs.getString("lokasi_event"),
              rs.getString("tanggal"),
              rs.getString("jam"),
              rs.getString("foto"),
              rs.getString("nama_jenis"),
              rs.getString("fasilitas"),
              rs.getInt("jumlah"),
              rs.getDouble("subtotal"),
              rs.getString("tanggal_pesan"),
              rs.getString("status"));
          tiketPelanggan.add(tiket);
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return tiketPelanggan;
  }
}
