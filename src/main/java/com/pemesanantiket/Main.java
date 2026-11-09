package com.pemesanantiket;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Main extends Application {
  @Override
  public void start(Stage primaryStage) throws Exception {

    Font.loadFont(getClass().getResourceAsStream("/com/pemesanantiket/fonts/BricolageGrotesque-Regular.ttf"), 12);
    Font.loadFont(getClass().getResourceAsStream("/com/pemesanntiket/fonts/BricolageGrotesque-Bold.ttf"), 12);

    Parent root = FXMLLoader.load(getClass().getResource("/com/pemesanantiket/view/dbPelanggan.fxml"));
    primaryStage.setTitle("BeliTiketYuks");

    try {
      Image icon = new Image(getClass().getResourceAsStream("/com/pemesanantiket/images/logo.png"));
      primaryStage.getIcons().add(icon);
    } catch (Exception e) {
      System.out.println("Logo tidak ditemukan! Cek path gambarnya.");
    }
    Scene scene = new Scene(root);
    primaryStage.setScene(scene);
    primaryStage.setMaximized(true);
    primaryStage.show();
  }

  public static void main(String[] args) {
    launch(args);
  }
}
