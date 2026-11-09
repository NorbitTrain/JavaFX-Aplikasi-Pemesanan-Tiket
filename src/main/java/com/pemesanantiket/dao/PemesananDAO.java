package com.pemesanantiket.dao;

import com.pemesanantiket.exception.JadwalLewatException;
import com.pemesanantiket.exception.TiketHabisException;
import java.sql.Connection;
import com.pemesanantiket.config.Koneksi;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class PemesananDAO {
  public void simpanPemesanan(int idPelanggan, int idJadwal, int idTiket, int jumlah, String metodePembayaran,
      double total)
      throws TiketHabisException, JadwalLewatException, Exception {

    Connection conn = null;

    try {
      conn = Koneksi.getConnection();
      conn.setAutoCommit(false);

      String sqlCekJadwal = "SELECT tanggal, jam, kapasitas FROM jadwal WHERE id_jadwal = ?";
      PreparedStatement psCekJadwal = conn.prepareStatement(sqlCekJadwal);
      psCekJadwal.setInt(1, idJadwal);
      ResultSet rsJadwal = psCekJadwal.executeQuery();

      if (rsJadwal.next()) {
        LocalDate tanggalJadwal = rsJadwal.getDate("tanggal").toLocalDate();
        LocalTime jamJadwal = rsJadwal.getTime("jam").toLocalTime();
        LocalDateTime tanggalWaktuJadwal = LocalDateTime.of(tanggalJadwal, jamJadwal);

        int kapasitas = rsJadwal.getInt("kapasitas");

        if (tanggalWaktuJadwal.isBefore(LocalDateTime.now())) {
          throw new JadwalLewatException("Jadwal sudah lewat.");
        }

        String sqlCekTiket = "SELECT SUM(jumlah) AS terpakai FROM detail_pemesanan WHERE id_jadwal = ?";
        PreparedStatement psCekTiket = conn.prepareStatement(sqlCekTiket);
        psCekTiket.setInt(1, idJadwal);
        ResultSet rsTiket = psCekTiket.executeQuery();
        int terpakai = 0;

        if (rsTiket.next()) {
          terpakai = rsTiket.getInt("terpakai");
        }

        if (terpakai + jumlah > kapasitas) {
          throw new TiketHabisException("Tiket untuk jadwal ini sudah habis.");
        }
      }

      String sqlInsertPemesanan = "INSERT INTO pemesanan (id_pelanggan, metode_bayar, total) VALUES (?, ?, ?)";
      PreparedStatement psInsertPemesanan = conn.prepareStatement(sqlInsertPemesanan,
          PreparedStatement.RETURN_GENERATED_KEYS);

      psInsertPemesanan.setInt(1, idPelanggan);
      psInsertPemesanan.setString(2, metodePembayaran);
      psInsertPemesanan.setDouble(3, total);
      psInsertPemesanan.executeUpdate();

      int idPemesananBaru = 0;
      ResultSet generatedKeys = psInsertPemesanan.getGeneratedKeys();
      if (generatedKeys.next()) {
        idPemesananBaru = generatedKeys.getInt(1);
      }

      String sqlInsertDetail = "INSERT INTO detail_pemesanan (id_pemesanan, id_jadwal, id_tiket, jumlah, subtotal) VALUES (?, ?, ?, ?, ?)";
      PreparedStatement psInsertDetail = conn.prepareStatement(sqlInsertDetail);
      psInsertDetail.setInt(1, idPemesananBaru);
      psInsertDetail.setInt(2, idJadwal);
      psInsertDetail.setInt(3, idTiket);
      psInsertDetail.setInt(4, jumlah);
      psInsertDetail.setDouble(5, total);
      psInsertDetail.executeUpdate();

      conn.commit();
      System.out.println("Pemesanan berhasil disimpan.");

    } catch (TiketHabisException | JadwalLewatException e) {
      if (conn != null)
        conn.rollback();
      throw e;
    } catch (Exception e) {
      if (conn != null)
        conn.rollback();
      throw new Exception("Terjadi kesalahan saat menyimpan pemesanan: " + e.getMessage());
    } finally {
      if (conn != null) {
        conn.setAutoCommit(true);
        conn.close();
      }
    }
  }
}
