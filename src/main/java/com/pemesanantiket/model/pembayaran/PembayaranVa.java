package com.pemesanantiket.model.pembayaran;

import java.util.UUID;

import com.pemesanantiket.Utils.FormatRupiah;

import java.util.Map;

public class PembayaranVa implements Pembayaran {
  private String kodeBayar;
  private String bankTujuan;
  private String noRek;
  private double total;

  private static final Map<String, String> daftarRekening = Map.of(
      "BCA", "BCA - 0398-3279-3294-3942",
      "BNI", "BNI - 1234-5678-9012-3456",
      "BRI", "BRI - 9876-5432-1098-7654",
      "Mandiri", "Mandiri - 5678-1234-5678-1234");

  public PembayaranVa(String bankTujuan) {
    this.bankTujuan = bankTujuan;
    this.noRek = daftarRekening.get(bankTujuan);
    String acak = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    this.kodeBayar = "VA-" + acak;
  }

  @Override
  public void prosesPembayaran(double total) {
    this.total = total;
    System.out.println("==== Pembayaran Virtual Account ====");
    System.out.println("Kode Transaksi  : " + kodeBayar);
    System.out.println("Nomor VA        : " + noRek);
    System.out.println("Total Bayar     : Rp " + total);
    System.out.println("====================================");
  }

  @Override
  public String getNamaMetode() {
    return "Virtual Account";
  }

  @Override
  public String getKodeBayar() {
    return this.kodeBayar;
  }

  @Override
  public String getInstruksi() {
    return "1. Masuk ke menu Transfer Virtual Account pada MBanking Anda (" + bankTujuan
        + ")\n2. Masukkan nomor VA di atas\n3. Pastikan nominal sesuai (Rp " + FormatRupiah.format(this.total)
        + ") lalu selesaikan transaksi";
  }

  @Override
  public boolean isTampilkanQris() {
    return false;
  }

  @Override
  public String getNomorTujuan() {
    return this.noRek;
  }
}
