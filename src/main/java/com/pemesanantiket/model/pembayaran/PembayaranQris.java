package com.pemesanantiket.model.pembayaran;

import java.util.UUID;

import com.pemesanantiket.Utils.FormatRupiah;

public class PembayaranQris implements Pembayaran {
  private String kodeBayar;
  private double total;

  public PembayaranQris() {
    String acak = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    this.kodeBayar = "QRIS-" + acak;
  }

  @Override
  public void prosesPembayaran(double total) {
    this.total = total;
    System.out.println("======= Pembayaran QRIS ========");
    System.out.println("Kode Transaksi : " + kodeBayar);
    System.out.println("Total Bayar    : Rp " + total);
    System.out.println("================================");
  }

  @Override
  public String getNamaMetode() {
    return "QRIS";
  }

  @Override
  public String getKodeBayar() {
    return this.kodeBayar;
  }

  @Override
  public String getInstruksi() {
    return "1. Buka Aplikasi e-wallet atau m-banking Anda\n2. Scan kode QRIS yang tertera\n3.  Masukkan nominal "
        + FormatRupiah.format(this.total) + " dan konfirmasi";
  }

  @Override
  public boolean isTampilkanQris() {
    return true;
  }

  @Override
  public String getNomorTujuan() {
    return "";
  }
}
