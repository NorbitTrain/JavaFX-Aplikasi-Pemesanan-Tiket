package com.pemesanantiket.model.pembayaran;

import java.util.UUID;

import com.pemesanantiket.Utils.FormatRupiah;

public class PembayaranEwallet implements Pembayaran {
  private String kodeBayar;
  private String noTujuan;
  private double total;

  public PembayaranEwallet() {
    String acak = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    this.kodeBayar = "EW-" + acak;
    this.noTujuan = "0819-9761-9093";
  }

  @Override
  public void prosesPembayaran(double total) {
    this.total = total;
    System.out.println("======= Pembayaran E-Wallet ========");
    System.out.println("Kode Transaksi : " + kodeBayar);
    System.out.println("No. Tujuan     : " + noTujuan);
    System.out.println("Total Bayar    : Rp " + total);
    System.out.println("================================");
  }

  @Override
  public String getNamaMetode() {
    return "Ewallet";
  }

  @Override
  public String getKodeBayar() {
    return this.kodeBayar;
  }

  @Override
  public String getInstruksi() {
    return "1. Buka aplikasi E-Wallet Anda\n2. Pilih menu kirim / transfer ke Nomor HP\n3. Pastikan nomor tujuan: "
        + noTujuan + "\n4. Masukkan nominal " + FormatRupiah.format(this.total) + " dan konfirmasi";
  }

  @Override
  public boolean isTampilkanQris() {
    return false;
  }

  @Override
  public String getNomorTujuan() {
    return this.noTujuan;
  }
}
