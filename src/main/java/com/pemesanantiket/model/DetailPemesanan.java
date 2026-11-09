package com.pemesanantiket.model;

public class DetailPemesanan {
  private int idDetail;
  private int idPemesanan;
  private int idJadwal;
  private int idTiket;
  private int jumlah;
  private double subTotal;

  public DetailPemesanan(int idDetail, int idPemesanan, int idJadwal, int idTiket, int jumlah, double subTotal) {
    this.idDetail = idDetail;
    this.idPemesanan = idPemesanan;
    this.idJadwal = idJadwal;
    this.idTiket = idTiket;
    this.jumlah = jumlah;
    this.subTotal = subTotal;
  }

  public int getIdDetail() {
    return idDetail;
  }

  public int getIdPemesanan() {
    return idPemesanan;
  }

  public int getIdJadwal() {
    return idJadwal;
  }

  public int getIdTiket() {
    return idTiket;
  }

  public int getJumlah() {
    return jumlah;
  }

  public double getSubTotal() {
    return subTotal;
  }
}
