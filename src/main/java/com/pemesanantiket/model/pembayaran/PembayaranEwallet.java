package com.pemesanantiket.model.pembayaran;

public class PembayaranEwallet implements Pembayaran {
  @Override
  public void prosesPembayaran(double total) {
    System.out.println("Proses pembayaran e-wallet sebesar: " + total);
  }
}
