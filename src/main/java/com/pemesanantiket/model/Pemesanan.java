package com.pemesanantiket.model;

public class Pemesanan {
  private int idPemesanan;
  private int idPelanggan;
  private String tanggalPesan;
  private String status;
  private String metodeBayar;
  private double total;

  public Pemesanan(int idPemesanan, int idPelanggan, String tanggalPesan, String status, String metodeBayar, double total) {
    this.idPemesanan = idPemesanan;
    this.idPelanggan = idPelanggan;
    this.tanggalPesan = tanggalPesan;
    this.status = status;
    this.metodeBayar = metodeBayar;
    this.total = total;
  }

  public int getIdPemesanan() {
    return idPemesanan;
  }

  public int getIdPelanggan() {
    return idPelanggan;
  }

  public String getTanggalPesan() {
    return tanggalPesan;
  }

  public String getStatus() {
    return status;
  }

  public String getMetodeBayar() {
    return metodeBayar;
  }

  public double getTotal() {
    return total;
  }
}
