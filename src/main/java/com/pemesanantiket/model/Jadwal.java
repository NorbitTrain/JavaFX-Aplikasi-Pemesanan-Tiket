package com.pemesanantiket.model;

import com.pemesanantiket.Utils.*;

public class Jadwal {
  private int idJadwal;
  private String namaEvent;
  private String lokasiEvent;
  private String tanggal;
  private String jam;
  private double hargaDasar;
  private String foto;

  public Jadwal(int idJadwal, String namaEvent, String lokasiEvent, String tanggal, String jam, double hargaDasar,
      String foto) {
    this.idJadwal = idJadwal;
    this.namaEvent = namaEvent;
    this.lokasiEvent = lokasiEvent;
    this.tanggal = tanggal;
    this.jam = jam;
    setHargaDasar(hargaDasar);
    this.foto = foto;
  }

  public void setHargaDasar(double hargaDasar) {
    if (hargaDasar <= 0) {
      Popup.showError("Error Input", "Harga dasar harus lebih besar dari 0.");
    } else {
      this.hargaDasar = hargaDasar;
    }
  }

  public int getIdJadwal() {
    return idJadwal;
  }

  public String getNamaEvent() {
    return namaEvent;
  }

  public String getLokasiEvent() {
    return lokasiEvent;
  }

  public String getTanggal() {
    return tanggal;
  }

  public String getJam() {
    return jam;
  }

  public double getHargaDasar() {
    return hargaDasar;
  }

  public String getFoto() {
    return foto;
  }
}
