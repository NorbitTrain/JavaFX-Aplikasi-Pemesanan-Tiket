package com.pemesanantiket.controller;

import com.pemesanantiket.model.Pelanggan;
import com.pemesanantiket.model.Users;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class DbPelanggan {
  @FXML 
  private Label usnameNav;
  @FXML 
  private Label helloLabel;

  @FXML 
  public void setUSer(Users user){
    if (user != null){
      usnameNav.setText(user.getUsername());
    }
  }

  @FXML 
  public void setName(Pelanggan pl){
    if (pl != null){
      helloLabel.setText("Hello, " + pl.getNama());
    }
  }
}
