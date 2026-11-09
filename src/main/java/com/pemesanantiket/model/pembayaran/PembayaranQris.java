package com.pemesanantiket.model.pembayaran;

public class PembayaranQris implements Pembayaran {
  @Override
  public void prosesPembayaran(double total) {
    System.out.println("======= Pembayaran QRIS ========");
    System.out.println("================================");
    System.out.println("======Instruksi Pembayaran======");
    System.out.println("=  1. Scan kode QRIS           =");
    System.out.println("=  2. Konfirmasi pembayaran    =");
    System.out.println("================================");
    System.out.println("=Total Bayar : Rp " + total + "  =");
    System.out.println("================================");
  }
}
