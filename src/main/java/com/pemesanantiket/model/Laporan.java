package com.pemesanantiket.model;

public class Laporan {
  private int idPemesanan;
  private String tanggalPemesanan;
  private String namaPelanggan;
  private String namaJadwal;
  private String namaTiket;
  private int jumlah;
  private double totalHarga;
  private String status;
  private String metodePembayaran;

  public Laporan(int idPemesanan, String tanggalPemesanan, String namaPelanggan, String namaJadwal, String namaTiket, int jumlah, double totalHarga,String status, String metodePembayaran) {
    this.idPemesanan = idPemesanan;
    this.tanggalPemesanan = tanggalPemesanan;
    this.namaPelanggan = namaPelanggan;
    this.namaJadwal = namaJadwal;
    this.namaTiket = namaTiket;
    this.jumlah = jumlah;
    this.totalHarga = totalHarga;
    this.status = status;
    this.metodePembayaran = metodePembayaran;
  }

  public int getIdPemesanan() {
    return idPemesanan;
  }

  public String getTanggalPemesanan() {
    return tanggalPemesanan;
  }

  public String getNamaPelanggan() {
    return namaPelanggan;
  }

  public String getNamaJadwal() {
    return namaJadwal;
  }

  public String getNamaTiket() {
    return namaTiket;
  }

  public int getJumlah() {
    return jumlah;
  }

  public double getTotalHarga() {
    return totalHarga;
  }

  public String getStatusPembayaran() {
    return status;
  }

  public String getMetodePembayaran() {
    return metodePembayaran;
  }
}
