package com.pemesanantiket.controller;

import java.util.*;

import com.pemesanantiket.Utils.*;
import com.pemesanantiket.dao.*;
import com.pemesanantiket.exception.*;
import com.pemesanantiket.model.*;
import com.pemesanantiket.model.pembayaran.*;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Pembelian {
  @FXML
  private ImageView imgFoto;
  @FXML
  private Label lblNama;
  @FXML
  private Label lblTanggal;
  @FXML
  private Label lblLokasi;
  @FXML
  private Label lblJam;
  @FXML
  private Label usnameNav;
  @FXML
  private VBox jenisTiket;
  @FXML
  private Label lblTotalHarga;
  @FXML
  private Button btnBeli;
  @FXML
  private Button backBtn;
  @FXML
  private Label naPem;
  @FXML
  private Label noTelp;
  @FXML
  private ToggleButton btnQris;
  @FXML
  private ToggleButton btnVa;
  @FXML
  private ToggleButton btnEw;
  @FXML
  private ComboBox<String> cmbBank;

  private ToggleGroup mbGroup;

  private Jadwal jadwalInput;
  private Map<Integer, Integer> keranjang = new HashMap<>();
  private Map<Integer, Double> hargaTiket = new HashMap<>();

  public void initialize() {
    mbGroup = new ToggleGroup();
    btnQris.setToggleGroup(mbGroup);
    btnVa.setToggleGroup(mbGroup);
    btnEw.setToggleGroup(mbGroup);

    btnQris.setSelected(true);
    cmbBank.getItems().addAll("BCA", "BNI", "BRI", "Mandiri");
    mbGroup.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
      boolean isVaSelected = newValue == btnVa;
      cmbBank.setVisible(isVaSelected);
      ;
      cmbBank.setManaged(isVaSelected);
    });

    new PemesananDAO().TiketTidakDiBayar();
  }

  public void setJadwal(Jadwal jadwalInput) {
    this.jadwalInput = jadwalInput;

    lblNama.setText(jadwalInput.getNamaEvent());
    lblTanggal.setText(jadwalInput.getTanggal());
    lblLokasi.setText(jadwalInput.getLokasiEvent());
    lblJam.setText(jadwalInput.getJam());

    imgFoto.setImage(ImageHelper.loadFotoEvent(jadwalInput.getFoto()));

    String namaFileFoto = jadwalInput.getFoto() != null ? jadwalInput.getFoto().trim() : "";
    if (!namaFileFoto.isEmpty()) {
      java.io.InputStream is = getClass().getResourceAsStream("/com/pemesanantiket/images/event/" + namaFileFoto);
      if (is != null) {
        imgFoto.setImage(new Image(is));
      }
    }

    loadDataTiket();
  }

  private void loadDataTiket() {
    jenisTiket.getChildren().clear();
    keranjang.clear();
    hargaTiket.clear();

    JenisTiketDAO dao = new JenisTiketDAO();
    List<JenisTiket> listTiket = dao.getAllByIdJadwal(jadwalInput.getIdJadwal());

    if (listTiket.isEmpty()) {
      System.out.println("Cek Data Base Tiket");
    } else {
      for (JenisTiket tiket : listTiket) {
        double harga = jadwalInput.getHargaDasar() * tiket.getFaktorHarga();
        hargaTiket.put(tiket.getIdTiket(), harga);

        try {
          FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/pemesanantiket/view/cardTiket.fxml"));
          Parent p = loader.load();

          CardTiket cardTiket = loader.getController();

          cardTiket.setData(
              tiket.getIdTiket(),
              tiket.getNamaJenis(),
              tiket.getFasilitas(),
              harga,
              tiket.getKuota(),
              this);

          jenisTiket.getChildren().add(p);

        } catch (Exception e) {
          System.out.println("Error");
          e.printStackTrace();
        }
      }
    }
  }

  private double hitungTotal() {
    double total = 0;

    for (Map.Entry<Integer, Integer> entry : keranjang.entrySet()) {
      int id = entry.getKey();
      int qty = entry.getValue();
      total += (hargaTiket.get(id) * qty);
    }

    return total;
  }

  public void updateTiket(int idTiket, int jumlahBaru, double hargaTIket) {
    if (jumlahBaru <= 0) {
      keranjang.remove(idTiket);
    } else {
      keranjang.put(idTiket, jumlahBaru);
      hargaTiket.put(idTiket, hargaTIket);
    }

    lblTotalHarga.setText(FormatRupiah.format(hitungTotal()));
  }

  @FXML
  public void setUser(Users user) {
    if (user != null) {
      usnameNav.setText(user.getUsername());
    } else {
      System.out.println("data tidak di temukan");
    }
  }

  public void back() {
    try {
      Stage stage = (Stage) backBtn.getScene().getWindow();

      FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/pemesanantiket/view/dbPelanggan.fxml"));
      Parent p = loader.load();

      DbPelanggan dbCtrl = loader.getController();

      Users user = UserSession.getSession().getCurrUsers();
      Pelanggan pl = UserSession.getSession().getCurPelanggan();

      dbCtrl.setUser(user);
      dbCtrl.setName(pl);

      Scene scene = new Scene(p);
      stage.setScene(scene);
      stage.setTitle("Dashboard Pelanggan");
      stage.setMaximized(false);
      stage.setMaximized(true);

    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @FXML
  public void setNaPem(Pelanggan pl) {
    if (pl != null) {
      naPem.setText(pl.getNama());
    }
  }

  @FXML
  public void setNoTelp(Pelanggan pl) {
    if (pl != null) {
      noTelp.setText(pl.getNoTelp());
    }
  }

  public void beliTiket() {
    double total = hitungTotal();
    if (total <= 0) {
      Popup.showInfo("Informasi", "Pilih setidaknya 1 Tiket Untuk Dibeli");
      return;
    }

    Toggle selected = mbGroup.getSelectedToggle();
    Pembayaran metodeBayar;

    if (selected == btnQris) {
      metodeBayar = new PembayaranQris();
    } else if (selected == btnVa) {
      metodeBayar = new PembayaranVa(cmbBank.getValue());
    } else if (selected == btnEw) {
      metodeBayar = new PembayaranEwallet();
    } else {
      Popup.showInfo("Informasi", "Pilih Metode Pembayaran");
      return;
    }

    Pelanggan pl = UserSession.getSession().getCurPelanggan();

    try {
      PemesananDAO pemesanan = new PemesananDAO();
      int idPemesananBaru = pemesanan.simpanPemesanan(pl.getIdPelanggan(), jadwalInput, keranjang,
          metodeBayar.getNamaMetode(), total);

      Stage stage = (Stage) btnBeli.getScene().getWindow();

      FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/pemesanantiket/view/bayar.fxml"));
      Parent p = loader.load();

      BayarController byrCtrl = loader.getController();
      byrCtrl.setDataPembayaran(idPemesananBaru, metodeBayar, total, jadwalInput);

      stage.setScene(new Scene(p));
      stage.setTitle("Pembayaran Tiket");
      stage.setMaximized(false);
      stage.setMaximized(true);
    } catch (JadwalLewatException e) {
      Popup.showWarning("Pesanan Gagal", "Maaf Pesanan Anda Gagal Karena Tiket Sudah Kadaluarsa");
    } catch (TiketHabisException e) {
      Popup.showWarning("Pesanan Gagal", "Maaf Pesanan Anda Gagal Karena Tiket Sudah Habis");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
