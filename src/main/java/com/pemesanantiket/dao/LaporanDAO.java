package com.pemesanantiket.dao;

import java.util.ArrayList;
import java.util.List;
import com.pemesanantiket.model.Laporan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LaporanDAO {

  public List<Laporan> getLaporanPenjualan(String tanggalMulai, String tanggalSelesai) {
    List<Laporan> listLaporan = new ArrayList<>();
    String sql = "SELECT p.id_pemesanan, p.tanggal_pesan, pl.nama AS nama_pelanggan, " +
        "j.nama_event AS nama_jadwal, jt.nama_jenis AS nama_tiket, " +
        "dp.jumlah, dp.subtotal AS total_harga, p.status, p.metode_bayar " +
        "FROM pemesanan p " +
        "JOIN pelanggan pl ON p.id_pelanggan = pl.id_pelanggan " +
        "JOIN detail_pemesanan dp ON p.id_pemesanan = dp.id_pemesanan " +
        "JOIN jadwal j ON dp.id_jadwal = j.id_jadwal " +
        "JOIN jenis_tiket jt ON dp.id_tiket = jt.id_tiket " +
        "WHERE DATE(p.tanggal_pesan) BETWEEN ? AND ? " +
        "ORDER BY p.id_pemesanan DESC";

    try (Connection conn = com.pemesanantiket.config.Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {

      ps.setString(1, tanggalMulai);
      ps.setString(2, tanggalSelesai);

      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          Laporan laporan = new Laporan(
              rs.getInt("id_pemesanan"),
              rs.getString("tanggal_pesan"),
              rs.getString("nama_pelanggan"),
              rs.getString("nama_jadwal"),
              rs.getString("nama_tiket"),
              rs.getInt("jumlah"),
              rs.getDouble("total_harga"),
              rs.getString("status"),
              rs.getString("metode_bayar"));
          listLaporan.add(laporan);
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return listLaporan;
  }

  public double getTotalPendapatan(String tanggalMulai, String tanggalSelesai) {
    double totalPendapatan = 0;
    String sql = "SELECT COALESCE(SUM(dp.subtotal), 0) AS total_pendapatan " +
        "FROM pemesanan p " +
        "JOIN detail_pemesanan dp ON p.id_pemesanan = dp.id_pemesanan " +
        "WHERE DATE(p.tanggal_pesan) BETWEEN ? AND ?" +
        "AND p.status = 'Lunas'";

    try (Connection conn = com.pemesanantiket.config.Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {

      ps.setString(1, tanggalMulai);
      ps.setString(2, tanggalSelesai);

      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
          totalPendapatan = rs.getDouble("total_pendapatan");
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return totalPendapatan;
  }
}
