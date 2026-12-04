package com.pemesanantiket.controller;

import java.util.*;

import com.pemesanantiket.Utils.Popup;
import com.pemesanantiket.Utils.UserSession;
import com.pemesanantiket.dao.*;
import com.pemesanantiket.model.*;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class DbPelanggan {
  @FXML
  private Label usnameNav;
  @FXML
  private Label helloLabel;
  @FXML
  private FlowPane cardContainer;
  @FXML
  private Button logoutBtn;
  @FXML
  private ScrollPane mainScrollPane;
  @FXML
  private VBox heroSection;
  @FXML
  private VBox eventSection;
  @FXML
  private VBox tiketSayaSection;

  @FXML
  private Label lblJudulSection;
  @FXML
  private Button btnSelengkapnya;
  @FXML
  private TextField searchField;
  @FXML
  private VBox tiketContainer;
  @FXML
  private Button btnNavJelajah;
  @FXML
  private Button btnNavTiket;

  private List<Jadwal> semuaJadwal = new ArrayList<>();
  private JadwalDAO jadwalDAO = new JadwalDAO();
  private DetailPemesananDAO detailDAO = new DetailPemesananDAO();

  public void initialize() {
    semuaJadwal = jadwalDAO.getAllJadwal();

    showHome();

    searchField.textProperty().addListener((obs, oldVal, newVal) -> {
      filterJadwal(newVal);
    });
  }

  @FXML
  public void setUser(Users user) {
    if (user != null) {
      usnameNav.setText(user.getUsername());
    }
  }

  @FXML
  public void setName(Pelanggan pl) {
    if (pl != null) {
      helloLabel.setText("Hello, " + pl.getNama());
    }
  }

  @FXML
  public void showHome() {
    btnNavJelajah.getStyleClass().remove("nav-btn-aktif");
    btnNavTiket.getStyleClass().remove("nav-btn-aktif");

    setSectionVisible(heroSection, true);
    setSectionVisible(eventSection, true);
    setSectionVisible(tiketSayaSection, false);

    lblJudulSection.setText("Konser Populer Minggu Ini");
    setSectionVisible(btnSelengkapnya, true);

    List<Jadwal> populer = semuaJadwal.stream().limit(6).toList();
    loadDataKonser(populer);
    mainScrollPane.setVvalue(0);
  }

  @FXML
  private void jelajahEvent() {

    if (!btnNavTiket.getStyleClass().contains("nav-btn-aktif")) {
      btnNavTiket.getStyleClass().add("nav-btn-aktif");
    }
    btnNavTiket.getStyleClass().remove("nav-btn-aktif");

    setSectionVisible(heroSection, false);
    setSectionVisible(eventSection, true);
    setSectionVisible(tiketSayaSection, false);

    lblJudulSection.setText("Jelajah Semua Konser");
    setSectionVisible(btnSelengkapnya, false);

    loadDataKonser(semuaJadwal);
    mainScrollPane.setVvalue(0);
  }

  @FXML
  private void tiketSaya() {
    if (!btnNavJelajah.getStyleClass().contains("nav-btn-aktif")) {
      btnNavTiket.getStyleClass().add("nav-btn-aktif");
    }
    btnNavJelajah.getStyleClass().remove("nav-btn-aktif");

    setSectionVisible(heroSection, false);
    setSectionVisible(eventSection, false);
    setSectionVisible(tiketSayaSection, true);

    loadTiketSaya();
    mainScrollPane.setVvalue(0);
  }

  private void filterJadwal(String keyword) {
    if (!eventSection.isVisible() || heroSection.isVisible()) {
      jelajahEvent();
    }

    if (keyword == null || keyword.trim().isEmpty()) {
      loadDataKonser(semuaJadwal);
      return;
    }

    List<Jadwal> hasilCari = jadwalDAO.searchJadwal(keyword.trim());
    loadDataKonser(hasilCari);
  }

  private void loadDataKonser(List<Jadwal> listJadwal) {
    cardContainer.getChildren().clear();

    for (Jadwal jadwal : listJadwal) {
      try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/pemesanantiket/view/cardHome.fxml"));
        Parent p = loader.load();

        CardHomeController cardCtrl = loader.getController();
        cardCtrl.setData(jadwal);

        cardContainer.getChildren().add(p);

      } catch (Exception e) {
        System.out.println("Card Error");
        e.printStackTrace();
      }
    }
  }

  private void loadTiketSaya() {
    tiketContainer.getChildren().clear();

    Pelanggan pl = UserSession.getSession().getCurPelanggan();

    if (pl == null) {
      return;
    }

    List<TiketPelanggan> daftarTiket = detailDAO.getTiketByPelanggan(pl.getIdPelanggan());

    if (daftarTiket.isEmpty()) {
      Label kosong = new Label("Kamu belum memiliki tiket konser. Yuk jelajah event sekarang!");
      kosong.getStyleClass().add("detail-text");
      tiketContainer.getChildren().add(kosong);
      return;
    }

    for (TiketPelanggan tiket : daftarTiket) {
      try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/pemesanantiket/view/tiketSaya.fxml"));
        Parent p = loader.load();

        TiketSayaController ctrl = loader.getController();
        ctrl.setData(tiket);

        tiketContainer.getChildren().add(p);
      } catch (Exception e) {
        e.printStackTrace();
      }
    }
  }

  private void setSectionVisible(Node node, boolean visible) {
    node.setVisible(visible);
    node.setManaged(visible);
  }

  @FXML
  public void logoutHandle() {
    boolean yakin = Popup.showConfirmation("LOGOUT", "Yakin Ingin Logout?");

    if (yakin) {
      try {
        UserSession.getSession().clearSession();
        Stage stage = (Stage) logoutBtn.getScene().getWindow();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/pemesanantiket/view/authView.fxml"));
        Parent p = loader.load();

        Scene scene = new Scene(p);
        stage.setScene(scene);
        stage.setTitle("BeliTiketYuks");
        stage.setMaximized(false);
        stage.setMaximized(true);
      } catch (Exception e) {
        e.printStackTrace();
        Popup.showError("Error", "Gagal Logout");
      }
    }
  }
}