package com.pemesanantiket.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.pemesanantiket.config.Koneksi;
import com.pemesanantiket.model.JenisTiket;

public class JenisTiketDAO implements Dao<JenisTiket, Integer> {

  @Override
  public List<JenisTiket> ambilSemua() {
    List<JenisTiket> jenisTiketList = new ArrayList<>();
    String sql = "SELECT * FROM jenis_tiket";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {

      while (rs.next()) {
        JenisTiket jenisTiket = new JenisTiket(
            rs.getInt("id_tiket"),
            rs.getString("nama_jenis"),
            rs.getString("fasilitas"),
            rs.getDouble("faktor_harga"),
            0);
        jenisTiketList.add(jenisTiket);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return jenisTiketList;
  }

  @Override
  public JenisTiket ambilById(Integer id) {
    return null;
  }

  public List<JenisTiket> getAllByIdJadwal(int idJadwal) {
    List<JenisTiket> jenisTiketJadwal = new ArrayList<>();
    String sql = "SELECT jt.*, (jdt.kuota - COALESCE(SUM(dp.jumlah), 0)) AS sisa_kuota " +
        "FROM jenis_tiket jt " +
        "JOIN jadwal_tiket jdt ON jt.id_tiket = jdt.id_tiket " +
        "LEFT JOIN detail_pemesanan dp ON jdt.id_jadwal = dp.id_jadwal AND jdt.id_tiket = dp.id_tiket " +
        "LEFT JOIN pemesanan p ON dp.id_pemesanan = p.id_pemesanan AND p.status = 'Lunas' " +
        "WHERE jdt.id_jadwal = ? " +
        "GROUP BY jt.id_tiket, jt.nama_jenis, jt.fasilitas, jt.faktor_harga, jdt.kuota";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, idJadwal);
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          int sisaKuota = Math.max(0, rs.getInt("sisa_kuota"));
          JenisTiket jenisTiket = new JenisTiket(
              rs.getInt("id_tiket"),
              rs.getString("nama_jenis"),
              rs.getString("fasilitas"),
              rs.getDouble("faktor_harga"),
              sisaKuota);
          jenisTiketJadwal.add(jenisTiket);
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return jenisTiketJadwal;
  }

  @Override
  public void save(JenisTiket jenisTiket) {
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

  @Override
  public void update(JenisTiket jenisTiket) {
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

  @Override
  public void delete(Integer idTiket) {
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
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          JenisTiket jenisTiket = new JenisTiket(
              rs.getInt("id_tiket"),
              rs.getString("nama_jenis"),
              rs.getString("fasilitas"),
              rs.getDouble("faktor_harga"),
              0);
          jenisTiketList.add(jenisTiket);
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return jenisTiketList;
  }

  public boolean simpanKuotaJadwalTiket(int idJadwal, int idTiket, int kuota) {
    String sqlCek = "SELECT COUNT(*) FROM jadwal_tiket WHERE id_jadwal = ? AND id_tiket = ?";
    String sqlUpdate = "UPDATE jadwal_tiket SET kuota = ? WHERE id_jadwal = ? AND id_tiket = ?";
    String sqlInsert = "INSERT INTO jadwal_tiket (id_jadwal, id_tiket, kuota) VALUES (?, ?, ?)";

    try (Connection conn = Koneksi.getConnection()) {
      boolean exists = false;
      try (PreparedStatement psCek = conn.prepareStatement(sqlCek)) {
        psCek.setInt(1, idJadwal);
        psCek.setInt(2, idTiket);
        try (ResultSet rs = psCek.executeQuery()) {
          if (rs.next()) {
            exists = rs.getInt(1) > 0;
          }
        }
      }

      if (exists) {
        try (PreparedStatement psUp = conn.prepareStatement(sqlUpdate)) {
          psUp.setInt(1, kuota);
          psUp.setInt(2, idJadwal);
          psUp.setInt(3, idTiket);
          return psUp.executeUpdate() > 0;
        }
      } else {
        try (PreparedStatement psIn = conn.prepareStatement(sqlInsert)) {
          psIn.setInt(1, idJadwal);
          psIn.setInt(2, idTiket);
          psIn.setInt(3, kuota);
          return psIn.executeUpdate() > 0;
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }

  public boolean hapusJadwalTiket(int idJadwal, int idTiket) {
    String sql = "DELETE FROM jadwal_tiket WHERE id_jadwal = ? AND id_tiket = ?";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, idJadwal);
      ps.setInt(2, idTiket);
      return ps.executeUpdate() > 0;
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }
}