package com.pemesanantiket.model;

public class Jadwal {
  private int idJadwal;
  private String namaEvent;
  private String lokasiEvent;
  private String tanggal;
  private String jam;
  private int kapasitas;
  private double hargaDasar;

  public Jadwal(int idJadwal, String namaEvent, String lokasiEvent, String tanggal, String jam, int kapasitas, double hargaDasar){
    this.idJadwal = idJadwal;
    this.namaEvent = namaEvent;
    this.lokasiEvent = lokasiEvent;
    this.tanggal = tanggal;
    this.jam = jam;
    this.kapasitas = kapasitas;
    this.hargaDasar = hargaDasar;
  }

  public int getIdJadwal(){
    return idJadwal;
  }

  public String getNamaEvent(){
    return namaEvent;
  }

  public String getLokasiEvent(){
    return lokasiEvent;
  }

  public String getTanggal(){
    return tanggal;
  }

  public String getJam(){
    return jam;
  }

  public int getKapasitas(){
    return kapasitas;
  }

  public double getHargaDasar(){
    return hargaDasar;
  }
}
