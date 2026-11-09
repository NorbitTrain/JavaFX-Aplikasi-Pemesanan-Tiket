package com.pemesanantiket.controller;

import com.pemesanantiket.Utils.Popup;
import com.pemesanantiket.dao.UserDAO;
import com.pemesanantiket.model.Users;

import java.io.IOException;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.util.Duration;
import javafx.stage.Stage;

public class AuthController {
  // --- Komponen Register ---
  @FXML
  private VBox registerPane;
  @FXML
  private Label regLabel;
  @FXML
  private TextField regUsernameField;
  @FXML
  private PasswordField regPasswordField;
  @FXML
  private TextField regNamaField;
  @FXML
  private TextField regNoTelpField;
  @FXML
  private TextArea regAlamatField;
  @FXML
  private Button regButton;

  // --- Komponen Login ---
  @FXML
  private VBox loginPane;
  @FXML
  private Label loginLabel;
  @FXML
  private TextField loginUsernameField;
  @FXML
  private PasswordField loginPasswordField;
  @FXML
  private Button loginButton;

  // --- Komponen Cover ---
  @FXML
  private VBox coverPane;
  @FXML
  private Label coverLabel;
  @FXML
  private Label coverSubLabel;
  @FXML
  private Button switchButton;

  @FXML
  public void initialize() {

    TextFormatter<String> telp = new TextFormatter<>(e -> {
      if (e.getControlNewText().matches("\\d*")) {
        return e;
      }
      return null;
    });

    regNoTelpField.setTextFormatter(telp);
  }

  private boolean isRegisterVisible = true;

  @FXML
  private void regHandle() {
    TranslateTransition transitionCover = new TranslateTransition();
    transitionCover.setNode(coverPane);
    transitionCover.setDuration(Duration.seconds(0.5));

    TranslateTransition tSButton = new TranslateTransition();
    tSButton.setNode(switchButton);
    tSButton.setDuration(Duration.seconds(0.5));

    if (regUsernameField.getText().trim().isEmpty() || regPasswordField.getText().trim().isEmpty()
        || regNamaField.getText().trim().isEmpty() || regNoTelpField.getText().trim().isEmpty()
        || regAlamatField.getText().trim().isEmpty()) {
      Popup.showWarning("Peringatan", "Username atau Password tidak boleh kosong!");
    } else {
      transitionCover.setToX(-300);
      tSButton.setToX(80);
      coverLabel.setText("Selamat Datang!");
      coverSubLabel.setText("Silahkan login untuk melanjutkan.");
      switchButton.setText("Belum Punya Akun?");
      isRegisterVisible = false;

      regUsernameField.clear();
      regPasswordField.clear();
      regNamaField.clear();
      regNoTelpField.clear();
      regAlamatField.clear();

      transitionCover.play();
      tSButton.play();
    }
  }

  @FXML
  private void switchHandle() {

    TranslateTransition transitionCover = new TranslateTransition();
    transitionCover.setNode(coverPane);
    transitionCover.setDuration(Duration.seconds(0.5));

    TranslateTransition tSButton = new TranslateTransition();
    tSButton.setNode(switchButton);
    tSButton.setDuration(Duration.seconds(0.5));

    if (isRegisterVisible == true) {
      transitionCover.setToX(-300);
      tSButton.setToX(80);
      coverLabel.setText("Selamat Datang Kembali!");
      coverSubLabel.setText("Silahkan login untuk melanjutkan.");
      switchButton.setText("Belum Punya Akun?");
      isRegisterVisible = false;
    } else {
      transitionCover.setToX(0);
      tSButton.setToX(0);
      coverLabel.setText("Selamat Datang!");
      coverSubLabel.setText("Silahkan daftarkan diri anda di BeliTiketYuks.");
      switchButton.setText("Sudah Punya Akun?");
      isRegisterVisible = true;
    }

    transitionCover.play();
    tSButton.play();
  }

  @FXML // Jangan lupa tambahkan anotasi @FXML
  public void logHandle() {
    String username = loginUsernameField.getText();
    String pw = loginPasswordField.getText();

    // 1. Cek jika kosong, tampilkan warning DAN RETURN (berhenti)
    if (username.isEmpty() || pw.isEmpty()) {
      Popup.showWarning("Peringatan", "Username atau Password tidak boleh kosong!");
      return;
    }

    UserDAO userDAO = new UserDAO();
    Users user = userDAO.Login(username, pw);

    if (user != null) {
      try {
        if (user.isAdmin()) {
          Popup.showInfo("Information", "Dashboard Admin Sedang Dalam Pengembangan");
        } else {
          Stage stage = (Stage) loginUsernameField.getScene().getWindow();

          FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/pemesanantiket/view/dbPelanggan.fxml"));
          Parent p = loader.load();

          DbPelanggan dbCtrl = loader.getController();
          dbCtrl.setUSer(user);

          Scene scene = new Scene(p);
          stage.setScene(scene);
          stage.setTitle("Dashboard Pelanggan");
          stage.centerOnScreen();
        }
      } catch (IOException e) {
        e.printStackTrace();
        Popup.showError("Error", "Gagal membuka halaman pelanggan.");
      }
    } else {
      Popup.showError("Login Gagal", "Username atau Password salah!");
    }
  }
}
