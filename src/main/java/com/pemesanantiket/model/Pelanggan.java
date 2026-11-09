package com.pemesanantiket.model;

public class Pelanggan {
  private int idPelanggan;
  private int idUser;
  private String nama;
  private String noTelp;
  private String alamat;

  public Pelanggan(int idPelanggan, int idUser, String nama, String noTelp, String alamat) {
    this.idPelanggan = idPelanggan;
    this.idUser = idUser;
    this.nama = nama;
    this.noTelp = noTelp;
    this.alamat = alamat;
  }

  public int getIdPelanggan() {
    return idPelanggan;
  }

  public int getIdUser() {
    return idUser;
  }

  public String getNama() {
    return nama;
  }

  public String getNoTelp() {
    return noTelp;
  }

  public String getAlamat() {
    return alamat;
  }
}
