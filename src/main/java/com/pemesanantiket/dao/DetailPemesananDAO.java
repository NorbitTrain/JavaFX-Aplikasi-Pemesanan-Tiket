package com.pemesanantiket.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.pemesanantiket.config.Koneksi;
import com.pemesanantiket.model.DetailPemesanan;

public class DetailPemesananDAO {
  public List<DetailPemesanan> getDetailPemesananByIdPemesanan(int idPemesanan) {
    List<DetailPemesanan> detailList = new ArrayList<>();
    String sql = "SELECT * FROM detail_pemesanan WHERE id_pemesanan = ?";

    try (Connection conn = Koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, idPemesanan);

      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          DetailPemesanan detail = new DetailPemesanan(
            rs.getInt("id_detail"),
            rs.getInt("id_pemesanan"),
            rs.getInt("id_tiket"),
            rs.getInt("jumlah"),
            rs.getInt("id_jadwal"),
            rs.getDouble("subtotal"));
          detailList.add(detail);
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return detailList;
  }
}
