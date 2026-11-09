package com.pemesanantiket.model.Tiket;

public class TiketDuduk extends Tiket {

  public TiketDuduk() {
    super("Tiket Duduk", 4.0);
  }

  @Override
  public String getFasilitas() {
    return "Areal Berkursi + Snack";
  }
}
