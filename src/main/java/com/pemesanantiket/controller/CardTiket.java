package com.pemesanantiket.controller;

import com.pemesanantiket.Utils.FormatRupiah;
import com.pemesanantiket.Utils.Popup;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class CardTiket {

  private Pembelian parentController;
  private int idTiket;
  private double hargaAsli;
  private int jumlah = 0;
  private int sisaKuota = 0;

  @FXML
  private Label lblTiket;
  @FXML
  private Label lblKuota;
  @FXML
  private Label lblFasilitas;
  @FXML
  private Label lblHarga;
  @FXML
  private Label lblJumlah;

  public void setData(int idTiket, String namaTiket, String fasilitas, double harga, int kuota, Pembelian parent) {
    this.idTiket = idTiket;
    this.hargaAsli = harga;
    this.sisaKuota = kuota;
    this.parentController = parent;

    lblTiket.setText(namaTiket);
    lblFasilitas.setText(fasilitas);
    lblHarga.setText(FormatRupiah.format(harga));
    lblJumlah.setText("0");

    lblKuota.getStyleClass().removeAll("kuota-tersedia", "kuota-menipis", "kuota-habis");

    if (kuota <= 0) {
      lblKuota.setText("Sold Out");
      lblKuota.getStyleClass().add("kuota-habis");
    } else if (kuota <= 5) {
      lblKuota.setText("Sisa " + kuota + " tiket");
      lblKuota.getStyleClass().add("kuota-menipis");
    } else {
      lblKuota.setText("Sisa " + kuota + " tiket");
      lblKuota.getStyleClass().add("kuota-tersedia");
    }
  }

  @FXML
  private void plus() {
    if (sisaKuota <= 0) {
      Popup.showWarning("Tiket Habis", "Maaf, tiket kategori ini sudah habis (Sold Out).");
      return;
    }

    if (jumlah < sisaKuota) {
      jumlah++;
      lblJumlah.setText(String.valueOf(jumlah));
      parentController.updateTiket(idTiket, jumlah, hargaAsli);
    } else {
      Popup.showWarning("Batas Kuota", "Maksimal pembelian untuk tiket ini adalah " + sisaKuota + " tiket.");
    }
  }

  @FXML
  private void minus() {
    if (jumlah > 0) {
      jumlah--;
      lblJumlah.setText(String.valueOf(jumlah));
      parentController.updateTiket(idTiket, jumlah, hargaAsli);
    }
  }
}