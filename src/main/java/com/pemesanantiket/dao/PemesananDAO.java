package com.pemesanantiket.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.pemesanantiket.config.Koneksi;
import com.pemesanantiket.exception.JadwalLewatException;
import com.pemesanantiket.exception.TiketHabisException;
import com.pemesanantiket.model.Jadwal;
import com.pemesanantiket.model.JenisTiket;

public class PemesananDAO {

  public int simpanPemesanan(int idPelanggan, Jadwal jadwal, Map<Integer, Integer> keranjang, String metodePembayaran,
      double total) throws TiketHabisException, JadwalLewatException, Exception {

    JenisTiketDAO tiketDAO = new JenisTiketDAO();
    List<JenisTiket> listTiket = tiketDAO.getAllJenisTiketByIdJadwal(jadwal.getIdJadwal());
    Map<Integer, Double> mapFaktor = new HashMap<>();
    for (JenisTiket jt : listTiket) {
      mapFaktor.put(jt.getIdTiket(), jt.getFaktorHarga());
    }

    String sqlCekJadwal = "SELECT tanggal, jam FROM jadwal WHERE id_jadwal = ?";
    String sqlCekKuotaTiket = "SELECT kuota FROM jadwal_tiket WHERE id_jadwal = ? AND id_tiket = ?";
    String sqlCekTerpakai = "SELECT COALESCE(SUM(dp.jumlah), 0) AS terpakai FROM detail_pemesanan dp JOIN pemesanan p ON dp.id_pemesanan = p.id_pemesanan WHERE dp.id_jadwal = ? AND dp.id_tiket = ? AND p.status = 'Lunas'";
    String sqlInsertPemesanan = "INSERT INTO pemesanan (id_pelanggan, status, metode_bayar, total) VALUES (?, 'Pending', ?, ?)";
    String sqlInsertDetail = "INSERT INTO detail_pemesanan (id_pemesanan, id_jadwal, id_tiket, jumlah, subtotal) VALUES (?, ?, ?, ?, ?)";

    int idPemesananBaru = 0;

    try (Connection conn = Koneksi.getConnection()) {
      conn.setAutoCommit(false);

      try {
        try (PreparedStatement psCekJadwal = conn.prepareStatement(sqlCekJadwal)) {
          psCekJadwal.setInt(1, jadwal.getIdJadwal());
          try (ResultSet rsJadwal = psCekJadwal.executeQuery()) {
            if (rsJadwal.next()) {
              LocalDate tanggalJadwal = rsJadwal.getDate("tanggal").toLocalDate();
              LocalTime jamJadwal = rsJadwal.getTime("jam").toLocalTime();
              LocalDateTime tanggalWaktuJadwal = LocalDateTime.of(tanggalJadwal, jamJadwal);

              if (tanggalWaktuJadwal.isBefore(LocalDateTime.now())) {
                throw new JadwalLewatException("Jadwal sudah lewat.");
              }
            }
          }
        }

        for (Map.Entry<Integer, Integer> entry : keranjang.entrySet()) {
          int idTiket = entry.getKey();
          int jumlahBeli = entry.getValue();
          if (jumlahBeli <= 0) {
            continue;
          }

          int kuotaTiket = 0;
          try (PreparedStatement psKuota = conn.prepareStatement(sqlCekKuotaTiket)) {
            psKuota.setInt(1, jadwal.getIdJadwal());
            psKuota.setInt(2, idTiket);
            try (ResultSet rsKuota = psKuota.executeQuery()) {
              if (rsKuota.next()) {
                kuotaTiket = rsKuota.getInt("kuota");
              }
            }
          }

          int terpakai = 0;
          try (PreparedStatement psTerpakai = conn.prepareStatement(sqlCekTerpakai)) {
            psTerpakai.setInt(1, jadwal.getIdJadwal());
            psTerpakai.setInt(2, idTiket);
            try (ResultSet rsTerpakai = psTerpakai.executeQuery()) {
              if (rsTerpakai.next()) {
                terpakai = rsTerpakai.getInt("terpakai");
              }
            }
          }

          if (terpakai + jumlahBeli > kuotaTiket) {
            throw new TiketHabisException("Stok untuk salah satu jenis tiket yang dipilih tidak mencukupi.");
          }
        }

        try (PreparedStatement psInsertPemesanan = conn.prepareStatement(sqlInsertPemesanan,
            Statement.RETURN_GENERATED_KEYS)) {
          psInsertPemesanan.setInt(1, idPelanggan);
          psInsertPemesanan.setString(2, metodePembayaran);
          psInsertPemesanan.setDouble(3, total);
          psInsertPemesanan.executeUpdate();

          try (ResultSet generatedKeys = psInsertPemesanan.getGeneratedKeys()) {
            if (generatedKeys.next()) {
              idPemesananBaru = generatedKeys.getInt(1);
            }
          }
        }

        try (PreparedStatement psInsertDetail = conn.prepareStatement(sqlInsertDetail)) {
          for (Map.Entry<Integer, Integer> entry : keranjang.entrySet()) {
            int idTiket = entry.getKey();
            int jumlah = entry.getValue();
            if (jumlah <= 0) {
              continue;
            }
            double faktor = mapFaktor.getOrDefault(idTiket, 1.0);
            double subtotal = jadwal.getHargaDasar() * faktor * jumlah;

            psInsertDetail.setInt(1, idPemesananBaru);
            psInsertDetail.setInt(2, jadwal.getIdJadwal());
            psInsertDetail.setInt(3, idTiket);
            psInsertDetail.setInt(4, jumlah);
            psInsertDetail.setDouble(5, subtotal);
            psInsertDetail.addBatch();
          }
          psInsertDetail.executeBatch();
        }

        conn.commit();
        return idPemesananBaru;

      } catch (TiketHabisException | JadwalLewatException e) {
        conn.rollback();
        throw e;
      } catch (Exception e) {
        conn.rollback();
        throw new Exception("Terjadi kesalahan saat menyimpan pemesanan: " + e.getMessage());
      } finally {
        conn.setAutoCommit(true);
      }
    }
  }

public boolean updateStatusLunas(int idPemesanan) {
    String sql = "UPDATE pemesanan "
            + "SET status = 'Lunas' "
            + "WHERE id_pemesanan = ? "
            + "AND status = 'Pending' "
            + "AND tanggal_pesan >= NOW() - INTERVAL 15 MINUTE";
    try (Connection conn = Koneksi.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, idPemesanan);
        return ps.executeUpdate() > 0;
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

  public LocalDateTime getTanggalPemesanan(int idPemesanan) {
    String sql = "SELECT tanggal_pesan FROM pemesanan WHERE id_pemesanan = ?";
    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, idPemesanan);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
          return rs.getTimestamp("tanggal_pesan").toLocalDateTime();
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return null;
  }

  public void batalPemesanan(int idPemesanan) {
    String sqlCekStatus = "SELECT status FROM pemesanan WHERE id_pemesanan = ? FOR UPDATE";
    String sqlGetDetail = "SELECT id_jadwal, id_tiket, jumlah FROM detail_pemesanan WHERE id_pemesanan = ?";
    String sqlKembalikanStok = "UPDATE jadwal_tiket SET kuota = kuota + ? WHERE id_jadwal = ? AND id_tiket = ?";
    String sqlUbahStatus = "UPDATE pemesanan SET status = 'Batal' WHERE id_pemesanan = ?";

    try (Connection conn = Koneksi.getConnection()) {
      conn.setAutoCommit(false);

      try (PreparedStatement psCek = conn.prepareStatement(sqlCekStatus);
          PreparedStatement psGetDetail = conn.prepareStatement(sqlGetDetail);
          PreparedStatement psKembalikanStok = conn.prepareStatement(sqlKembalikanStok);
          PreparedStatement psUbahStatus = conn.prepareStatement(sqlUbahStatus)) {

        psCek.setInt(1, idPemesanan);
        try (ResultSet rs = psCek.executeQuery()) {
          if (!rs.next() || !"Pending".equalsIgnoreCase(rs.getString("status"))) {
            conn.rollback();
            return;
          }
        }

        psGetDetail.setInt(1, idPemesanan);
        try (ResultSet rs = psGetDetail.executeQuery()) {
          while (rs.next()) {
            psKembalikanStok.setInt(1, rs.getInt("jumlah"));
            psKembalikanStok.setInt(2, rs.getInt("id_jadwal"));
            psKembalikanStok.setInt(3, rs.getInt("id_tiket"));
            psKembalikanStok.addBatch();
          }
        }
        psKembalikanStok.executeBatch();
        psUbahStatus.setInt(1, idPemesanan);
        psUbahStatus.executeUpdate();

        conn.commit();
      } catch (Exception e) {
        conn.rollback();
        throw e;
      } finally {
        conn.setAutoCommit(true);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void TiketTidakDiBayar() {
    String sql = "SELECT id_pemesanan FROM pemesanan WHERE status = 'Pending' AND tanggal_pesan < NOW() - INTERVAL 15 MINUTE";
    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {
      while (rs.next()) {
        batalPemesanan(rs.getInt("id_pemesanan"));
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}