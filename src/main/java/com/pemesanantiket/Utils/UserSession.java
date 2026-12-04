package com.pemesanantiket.Utils;

import com.pemesanantiket.model.Pelanggan;
import com.pemesanantiket.model.Users;

public class UserSession {
  private static UserSession session;
  private Users currUsers;
  private Pelanggan currPelanggan;

  public static UserSession getSession(){
    if (session == null) {
      session = new UserSession();
    }
    return session;
  }

  public void setCurrUser(Users currUsers){
    this.currUsers = currUsers;
  }

  public void setCurrPelanggan(Pelanggan currPelanggan){
    this.currPelanggan = currPelanggan;
  }

  public Users getCurrUsers(){
    return currUsers;
  }

  public Pelanggan getCurPelanggan(){
    return currPelanggan;
  }

  public void clearSession() {
    this.currUsers = null;
    this.currPelanggan = null;
  }
}
