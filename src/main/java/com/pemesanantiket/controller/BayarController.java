package com.pemesanantiket.controller;

import com.pemesanantiket.Utils.FormatRupiah;
import com.pemesanantiket.Utils.Popup;
import com.pemesanantiket.Utils.UserSession;
import com.pemesanantiket.dao.PemesananDAO;
import com.pemesanantiket.model.Jadwal;
import com.pemesanantiket.model.Pelanggan;
import com.pemesanantiket.model.pembayaran.*;
import com.pemesanantiket.model.Users;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class BayarController {

  @FXML
  private Label lblMetode;
  @FXML
  private Label lblEvent;
  @FXML
  private Label lblTotalBayar;
  @FXML
  private Label lblJudulKode;
  @FXML
  private Label lblKodeBayar;
  @FXML
  private Label lblNomorTujuan;
  @FXML
  private Label lblInstruksi;
  @FXML
  private ImageView imgQris;
  @FXML
  private Button btnBatal;
  @FXML
  private Button btnKonfirmasi;

  private Pembayaran metodePembayaran;
  private double totalBayar;
  private Jadwal jadwal;
  private int idPemesanan;

  public void setDataPembayaran(int idPemesananBaru, Pembayaran metode, double total, Jadwal jadwal) {
    this.idPemesanan = idPemesananBaru;
    this.metodePembayaran = metode;
    this.totalBayar = total;
    this.jadwal = jadwal;

    lblMetode.setText(metode.getNamaMetode());
    lblEvent.setText("Event: " + jadwal.getNamaEvent() + " (" + jadwal.getTanggal() + ")");
    lblTotalBayar.setText(FormatRupiah.format(total));
    lblNomorTujuan.setText(metode.getNomorTujuan());
    lblKodeBayar.setText(metode.getKodeBayar());
    lblInstruksi.setText(metode.getInstruksi());
    lblJudulKode.setText(metode.getNamaMetode());
    imgQris.setVisible(metode.isTampilkanQris());
    imgQris.setManaged(metode.isTampilkanQris());
  }

  @FXML
  public void konfirmasi() {
    PemesananDAO pemDao = new PemesananDAO();
    boolean lunas = pemDao.updateStatusLunas(this.idPemesanan);

    if (!lunas) {
      Popup.showError("Pembayaran Gagal", "Gagal memperbarui status pembayaran");
      return;
    }

    metodePembayaran.prosesPembayaran(totalBayar);

    Alert sukses = new Alert(Alert.AlertType.INFORMATION);
    sukses.setTitle("Pembayaran Berhasil");
    sukses.setHeaderText("Transaksi Sukses via " + metodePembayaran.getNamaMetode());
    sukses.setContentText(
        "Kode Referensi : " + metodePembayaran.getKodeBayar() + "\n" +
            "Total Dibayar  : " + FormatRupiah.format(totalBayar) + "\n\n" +
            "Terima kasih! E-Ticket Anda siap diterbitkan.");
    sukses.showAndWait();

    try {
      Stage stage = (Stage) btnKonfirmasi.getScene().getWindow();

      FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/pemesanantiket/view/dbPelanggan.fxml"));
      Parent p = loader.load();

      DbPelanggan ctrl = loader.getController();
      Pelanggan pl = UserSession.getSession().getCurPelanggan();
      Users user = UserSession.getSession().getCurrUsers();

      ctrl.setUser(user);
      ctrl.setName(pl);

      Scene scene = new Scene(p);
      stage.setScene(scene);
      stage.setMaximized(false);
      stage.setMaximized(true);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @FXML
  public void kembali() {
    try {
      PemesananDAO pemesananDAO = new PemesananDAO();
      pemesananDAO.batalPemesanan(this.idPemesanan);
      Stage stage = (Stage) btnBatal.getScene().getWindow();

      FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/pemesanantiket/view/pembelian.fxml"));
      Parent p = loader.load();

      Pembelian ctrl = loader.getController();
      Pelanggan pl = UserSession.getSession().getCurPelanggan();

      ctrl.setNaPem(pl);
      ctrl.setNoTelp(pl);
      ctrl.setJadwal(jadwal);

      Scene scene = new Scene(p);
      stage.setScene(scene);
      stage.setMaximized(false);
      stage.setMaximized(true);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}