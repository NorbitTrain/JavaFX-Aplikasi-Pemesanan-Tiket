package com.pemesanantiket.model.pembayaran;

public class PembayaranTransfer implements Pembayaran {
  @Override
  public void prosesPembayaran(double total) {
    System.out.println("==== Pembayaran Transfer ======");
    System.out.println("===============================");
    System.out.println("=====Instruksi Pembayaran======");
    System.out.println("= 1. Transfer ke rekening bank=");
    System.out.println("= Nomor Rekening : 1234567890 =");
    System.out.println("= 2. Konfirmasi pembayaran    =");
    System.out.println("===============================");
    System.out.println("=Total Bayar : Rp " + total + "  =");
    System.out.println("================================");
  }
  
}
