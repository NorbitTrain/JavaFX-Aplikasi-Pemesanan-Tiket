package com.pemesanantiket.model;

public class Users {
  private int idUser;
  private String username;
  private String role;

  public Users(int idUser, String username, String role){
    this.idUser = idUser;
    this.username = username;
    this.role = role;
  }

  public int getIdUser(){
    return idUser;
  }

  public String getUsername(){
    return username;
  }

  public String getRole(){
    return role;
  }

  public boolean isAdmin(){
    return role.equalsIgnoreCase("Admin");
  }
}
