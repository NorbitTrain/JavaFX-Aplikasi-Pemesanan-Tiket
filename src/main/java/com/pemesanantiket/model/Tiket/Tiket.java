package com.pemesanantiket.model.Tiket;

public abstract class Tiket{

  private String namaTiket;
  private double faktorHarga;

    public Tiket(String namaTiket, double faktorHarga) {
        this.namaTiket = namaTiket;
        this.faktorHarga = faktorHarga;
    }

  public double hitungHarga(double hargaDasar, int jumlah){
    return hargaDasar * faktorHarga * jumlah;
  }
  public abstract String getFasilitas();
  
  public String getNamaJenis() {
    return namaTiket;
  }
}
