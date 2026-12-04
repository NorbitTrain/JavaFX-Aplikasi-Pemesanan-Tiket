package com.pemesanantiket.controller;

import com.pemesanantiket.Utils.FormatRupiah;
import com.pemesanantiket.Utils.Popup;
import com.pemesanantiket.model.TiketPelanggan;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class TiketSayaController {

  @FXML
  private Label lblKodeBooking;
  @FXML
  private Label lblStatus;
  @FXML
  private Label lblNamaKonser;
  @FXML
  private Label lblTanggal;
  @FXML
  private Label lblLokasi;
  @FXML
  private Label lblKategoriTiket;
  @FXML
  private Label lblTotalHarga;

  private TiketPelanggan dataTiket;

  public void setData(TiketPelanggan tiket) {
    this.dataTiket = tiket;

    lblKodeBooking.setText("#" + tiket.getKodeBooking());
    lblStatus.setText(tiket.getStatus() != null ? tiket.getStatus().toUpperCase() : "LUNAS");
    lblNamaKonser.setText(tiket.getNamaEvent());
    lblTanggal.setText(tiket.getTanggal() + " | " + tiket.getJam());
    lblLokasi.setText(tiket.getLokasiEvent());
    lblKategoriTiket.setText(tiket.getNamaJenis() + " (" + tiket.getJumlah() + "x)");
    lblTotalHarga.setText(FormatRupiah.format(tiket.getSubtotal()));
  }

  @FXML
  private void onCardClick() {
    if (dataTiket == null) {
      return;
    }

    String detail = "Kode Booking : #" + dataTiket.getKodeBooking() + "\n"
        + "Event        : " + dataTiket.getNamaEvent() + "\n"
        + "Kategori     : " + dataTiket.getNamaJenis() + " (" + dataTiket.getJumlah() + "x)\n"
        + "Jadwal       : " + dataTiket.getTanggal() + " (" + dataTiket.getJam() + ")\n"
        + "Lokasi       : " + dataTiket.getLokasiEvent() + "\n"
        + "Fasilitas    : " + dataTiket.getFasilitas();

    Popup.showInfo("E-TICKET RESMI", detail);
  }
}