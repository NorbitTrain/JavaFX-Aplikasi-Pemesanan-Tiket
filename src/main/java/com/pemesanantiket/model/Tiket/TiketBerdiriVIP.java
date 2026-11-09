package com.pemesanantiket.model.Tiket;

public class TiketBerdiriVIP extends Tiket {

  public TiketBerdiriVIP() {
    super("Tiket Berdiri VIP", 2.0);
  }

  @Override
  public String getFasilitas() {
    return "Areal Berdiri Dekat Panggung";
  }
}
