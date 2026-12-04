package com.pemesanantiket.model;

public class TiketPelanggan {
  private int idPemesanan, idDetail, jumlah;
  private double subtotal;
  private String namaEvent, lokasiEvent, tanggal, jam, foto, namaJenis, fasilitas, tanggalPesan, status;

  public TiketPelanggan(int idPemesanan, int idDetail, String namaEvent, String lokasiEvent, String tanggal, String jam,
      String foto, String namaJenis, String fasilitas, int jumlah, double subtotal, String tanggalPesan,
      String status) {
    this.idPemesanan = idPemesanan;
    this.idDetail = idDetail;
    this.namaEvent = namaEvent;
    this.lokasiEvent = lokasiEvent;
    this.tanggal = tanggal;
    this.jam = jam;
    this.foto = foto;
    this.namaJenis = namaJenis;
    this.fasilitas = fasilitas;
    this.jumlah = jumlah;
    this.subtotal = subtotal;
    this.tanggalPesan = tanggalPesan;
    this.status = status;
  }

  public int getIdPemesanan() {
    return idPemesanan;
  }

  public int getIdDetail() {
    return idDetail;
  }

  public String getNamaEvent() {
    return namaEvent;
  }

  public String getLokasiEvent() {
    return lokasiEvent;
  }

  public String getTanggal() {
    return tanggal;
  }

  public String getJam() {
    return jam;
  }

  public String getFoto() {
    return foto;
  }

  public String getNamaJenis() {
    return namaJenis;
  }

  public String getFasilitas() {
    return fasilitas;
  }

  public int getJumlah() {
    return jumlah;
  }

  public double getSubtotal() {
    return subtotal;
  }

  public String getTanggalPesan() {
    return tanggalPesan;
  }

  public String getStatus() {
    return status;
  }

  public String getKodeBooking() {
    return String.format("BTY-%04d-%03d", idPemesanan, idDetail);
  }
}