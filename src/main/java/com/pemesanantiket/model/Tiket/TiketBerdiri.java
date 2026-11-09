package com.pemesanantiket.model.Tiket;

public class TiketBerdiri extends Tiket {

  public TiketBerdiri() {
    super("Tiket Berdiri", 0);
  }

  @Override
  public String getFasilitas() {
    return "Areal Berdiri";
  }
    
}
