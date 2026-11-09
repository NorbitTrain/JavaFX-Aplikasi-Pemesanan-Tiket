package com.pemesanantiket.model;

public class JenisTiket {
  private int idTiket;
  private String namaJenis;
  private String fasilitas;
  private double faktorHarga;

  public JenisTiket(int idTiket, String namaJenis, String fasilitas, double faktorHarga) {
    this.idTiket = idTiket;
    this.namaJenis = namaJenis;
    this.fasilitas = fasilitas;
    this.faktorHarga = faktorHarga;
  }

  public int getIdTiket() {
    return idTiket;
  }

  public String getNamaJenis() {
    return namaJenis;
  }

  public String getFasilitas() {
    return fasilitas;
  }

  public double getFaktorHarga() {
    return faktorHarga;
  }
}
