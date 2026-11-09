package com.pemesanantiket.Utils;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class Popup {

  public static void showInfo(String judul, String pesan) {
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle(judul);
    alert.setHeaderText(null);
    alert.setContentText(pesan);
    alert.showAndWait();
  }

  public static void showWarning(String judul, String pesan) {
    Alert alert = new Alert(Alert.AlertType.WARNING);
    alert.setTitle(judul);
    alert.setHeaderText(null);
    alert.setContentText(pesan);
    alert.showAndWait();
  }

  public static void showError(String judul, String pesan) {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle(judul);
    alert.setHeaderText(null);
    alert.setContentText(pesan);
    alert.showAndWait();
  }

  public static boolean showConfirmation(String judul, String pesan) {
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
    alert.setTitle(judul);
    alert.setHeaderText(null);
    alert.setContentText(pesan);

    return alert.showAndWait().get() == ButtonType.OK;
  }
}
