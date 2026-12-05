package com.pemesanantiket.controller;

import com.pemesanantiket.Utils.*;
import com.pemesanantiket.model.*;
import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;

public class CardHomeController {
  @FXML
  private ImageView imgFoto;
  @FXML
  private Label lblNama;
  @FXML
  private Label lblTanggal;
  @FXML
  private Label lblLokasi;
  @FXML
  private Label lblHarga;
  @FXML
  private Button btnBeli;
  @FXML
  private ImageView cartIcon;
  @FXML
  private StackPane fotoKonser;

  @FXML
  public void initialize() {
    javafx.scene.shape.Rectangle clip = new javafx.scene.shape.Rectangle(200, 125);
    fotoKonser.setClip(clip);
  }

  public void setData(Jadwal jadwal) {
    lblNama.setText(jadwal.getNamaEvent());
    lblTanggal.setText(jadwal.getTanggal());
    lblLokasi.setText(jadwal.getLokasiEvent());
    lblHarga.setText(FormatRupiah.format(jadwal.getHargaDasar()));

    imgFoto.setFitWidth(200);
    imgFoto.setFitHeight(125);
    imgFoto.setPreserveRatio(true);
    imgFoto.setImage(ImageHelper.loadFotoEvent(jadwal.getFoto()));

    String namaFileFoto = jadwal.getFoto() != null ? jadwal.getFoto().trim() : "";
    if (!namaFileFoto.isEmpty()) {
      java.io.InputStream is = getClass().getResourceAsStream("/com/pemesanantiket/images/event/" + namaFileFoto);
      if (is != null) {
        imgFoto.setImage(new Image(is));
      }
    }

    btnBeli.setOnMouseEntered(e -> {
      TranslateTransition geser = new TranslateTransition(Duration.millis(300), cartIcon);
      FadeTransition hilang = new FadeTransition(Duration.millis(300), cartIcon);
      geser.setToX(30);
      hilang.setToValue(0);
      new ParallelTransition(geser, hilang).play();
    });

    btnBeli.setOnMouseExited(e -> {
      TranslateTransition balik = new TranslateTransition(Duration.millis(300), cartIcon);
      FadeTransition muncul = new FadeTransition(Duration.millis(300), cartIcon);
      balik.setToX(0);
      muncul.setToValue(1);
      new ParallelTransition(balik, muncul).play();
    });

    btnBeli.setOnAction(e -> {
      try {
        Stage stage = (Stage) btnBeli.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/pemesanantiket/view/pembelian.fxml"));
        Parent p = loader.load();

        Pembelian pemCtrl = loader.getController();
        Pelanggan pl = UserSession.getSession().getCurPelanggan();

        pemCtrl.setNaPem(pl);
        pemCtrl.setNoTelp(pl);
        pemCtrl.setJadwal(jadwal);

        Scene scene = new Scene(p);
        stage.setScene(scene);
        stage.setMaximized(false);
        stage.setMaximized(true);
      } catch (Exception ex) {
        System.out.println("Error");
        ex.printStackTrace();
      }
    });
  }

  @FXML
  public void beliHandle() {
  }
}