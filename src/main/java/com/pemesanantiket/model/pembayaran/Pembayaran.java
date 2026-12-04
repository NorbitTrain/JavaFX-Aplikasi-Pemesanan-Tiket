package com.pemesanantiket.model.pembayaran;

public interface Pembayaran {
  void prosesPembayaran(double total);
  String getNamaMetode();
  String getKodeBayar();
  String getNomorTujuan();
  String getInstruksi();
  boolean isTampilkanQris();
}
