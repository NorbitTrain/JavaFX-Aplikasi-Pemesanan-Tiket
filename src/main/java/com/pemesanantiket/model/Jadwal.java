package com.pemesanantiket.model;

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
    this.hargaDasar = hargaDasar;
    this.foto = foto;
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
