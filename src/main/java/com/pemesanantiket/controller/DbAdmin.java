package com.pemesanantiket.controller;

import java.time.LocalDate;
import java.util.List;
import java.io.File;

import com.pemesanantiket.Utils.*;
import com.pemesanantiket.dao.*;
import com.pemesanantiket.model.*;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DbAdmin {

  @FXML
  private Button btnMenuPelanggan, btnMenuTiket, btnMenuJadwal, btnMenuLaporan, btnLogout;
  @FXML
  private VBox panePelanggan, paneTiket, paneJadwal, paneLaporan;
  @FXML
  private Label lblAdminName;

  @FXML
  private TextField txtCariPelanggan, txtPlIdUser, txtPlNama, txtPlTelp;
  @FXML
  private TextArea txtPlAlamat;
  @FXML
  private TableView<Pelanggan> tblPelanggan;
  @FXML
  private TableColumn<Pelanggan, Integer> colPlId, colPlIdUser;
  @FXML
  private TableColumn<Pelanggan, String> colPlNama, colPlTelp, colPlAlamat;
  private Pelanggan selectedPelanggan;

  @FXML
  private TextField txtCariTiket, txtTkNama, txtTkFaktor;
  @FXML
  private TextArea txtTkFasilitas;
  @FXML
  private TableView<JenisTiket> tblTiket;
  @FXML
  private TableColumn<JenisTiket, Integer> colTkId;
  @FXML
  private TableColumn<JenisTiket, String> colTkNama, colTkFasilitas;
  @FXML
  private TableColumn<JenisTiket, Double> colTkFaktor;
  private JenisTiket selectedTiket;

  @FXML
  private TextField txtCariJadwal, txtJdNama, txtJdLokasi, txtJdJam, txtJdHarga, txtJdFoto;
  @FXML
  private DatePicker dpJdTanggal;
  @FXML
  private TableView<Jadwal> tblJadwal;
  @FXML
  private TableColumn<Jadwal, Integer> colJdId;
  @FXML
  private TableColumn<Jadwal, String> colJdNama, colJdLokasi, colJdTanggal, colJdJam, colJdFoto;
  @FXML
  private TableColumn<Jadwal, Double> colJdHarga;
  private Jadwal selectedJadwal;

  @FXML
  private Label lblJadwalTerpilih;
  @FXML
  private ComboBox<JenisTiket> cbJadwalTiket;
  @FXML
  private TextField txtJtKuota;
  @FXML
  private TableView<JenisTiket> tblJadwalTiket;
  @FXML
  private TableColumn<JenisTiket, Integer> colJtIdTiket, colJtKuota;
  @FXML
  private TableColumn<JenisTiket, String> colJtNamaTiket, colJtFasilitas;
  private JenisTiket selectedJadwalTiket;

  @FXML
  private DatePicker dpLapMulai, dpLapSelesai;
  @FXML
  private ComboBox<String> cbLapEvent;
  @FXML
  private Label lblTotalPendapatan;
  @FXML
  private TableView<Laporan> tblLaporan;
  @FXML
  private TableColumn<Laporan, Integer> colLpId, colLpJumlah;
  @FXML
  private TableColumn<Laporan, String> colLpTanggal, colLpPelanggan, colLpJadwal, colLpTiket, colLpStatus, colLpMetode;
  @FXML
  private TableColumn<Laporan, Double> colLpTotal;

  private final PelangganDAO pelangganDAO = new PelangganDAO();
  private final JenisTiketDAO jenisTiketDAO = new JenisTiketDAO();
  private final JadwalDAO jadwalDAO = new JadwalDAO();
  private final LaporanDAO laporanDAO = new LaporanDAO();

  @FXML
  public void initialize() {
    Users admin = UserSession.getSession().getCurrUsers();
    if (admin != null) {
      lblAdminName.setText("Admin: " + admin.getUsername());
    }

    setupTabelPelanggan();
    setupTabelTiket();
    setupTabelJadwal();
    setupTabelJadwalTiket();
    setupTabelLaporan();

    loadPelanggan();
    loadTiket();
    loadJadwal();
    cbJadwalTiket.setItems(FXCollections.observableArrayList(jenisTiketDAO.getAllJenisTiket()));

    dpLapMulai.setValue(LocalDate.now().minusDays(30));
    dpLapSelesai.setValue(LocalDate.now());
    cbLapEvent.setItems(FXCollections.observableArrayList(laporanDAO.getNamaEvent()));
    cbLapEvent.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> filterLaporan());
    filterLaporan();
  }

  private void switchPane(VBox activePane, Button activeBtn) {
    panePelanggan.setVisible(false);
    panePelanggan.setManaged(false);
    paneTiket.setVisible(false);
    paneTiket.setManaged(false);
    paneJadwal.setVisible(false);
    paneJadwal.setManaged(false);
    paneLaporan.setVisible(false);
    paneLaporan.setManaged(false);

    btnMenuPelanggan.getStyleClass().remove("menu-aktif");
    btnMenuTiket.getStyleClass().remove("menu-aktif");
    btnMenuJadwal.getStyleClass().remove("menu-aktif");
    btnMenuLaporan.getStyleClass().remove("menu-aktif");

    activePane.setVisible(true);
    activePane.setManaged(true);
    activeBtn.getStyleClass().add("menu-aktif");
  }

  @FXML
  public void showPelanggan() {
    switchPane(panePelanggan, btnMenuPelanggan);
    loadPelanggan();
  }

  @FXML
  public void showTiket() {
    switchPane(paneTiket, btnMenuTiket);
    loadTiket();
  }

  @FXML
  public void showJadwal() {
    switchPane(paneJadwal, btnMenuJadwal);
    loadJadwal();
    cbJadwalTiket.setItems(FXCollections.observableArrayList(jenisTiketDAO.getAllJenisTiket()));
  }

  @FXML
  public void showLaporan() {
    switchPane(paneLaporan, btnMenuLaporan);
    filterLaporan();
  }

  private void setupTabelPelanggan() {
    colPlId.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getIdPelanggan()));
    colPlIdUser.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getIdUser()));
    colPlNama.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNama()));
    colPlTelp.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNoTelp()));
    colPlAlamat.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAlamat()));

    tblPelanggan.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, val) -> {
      if (val != null) {
        selectedPelanggan = val;
        txtPlIdUser.setText(String.valueOf(val.getIdUser()));
        txtPlNama.setText(val.getNama());
        txtPlTelp.setText(val.getNoTelp());
        txtPlAlamat.setText(val.getAlamat());
      }
    });
  }

  private void loadPelanggan() {
    tblPelanggan.setItems(FXCollections.observableArrayList(pelangganDAO.getAllPelanggan()));
  }

  @FXML
  public void cariPelanggan() {
    String key = txtCariPelanggan.getText().trim();
    if (key.isEmpty()) {
      loadPelanggan();
    } else {
      tblPelanggan.setItems(FXCollections.observableArrayList(pelangganDAO.searchPelangganByName(key)));
    }
  }

  @FXML
  public void tambahPelanggan() {
    try {
      int idUser = Integer.parseInt(txtPlIdUser.getText().trim());
      String nama = txtPlNama.getText().trim();
      String telp = txtPlTelp.getText().trim();
      String alamat = txtPlAlamat.getText().trim();

      if (nama.isEmpty() || telp.isEmpty()) {
        Popup.showWarning("Peringatan", "Nama dan No. Telepon wajib diisi!");
        return;
      }

      Pelanggan p = new Pelanggan(0, idUser, nama, telp, alamat);
      if (pelangganDAO.insertPelanggan(p)) {
        Popup.showInfo("Sukses", "Data pelanggan berhasil ditambahkan.");
        resetFormPelanggan();
        loadPelanggan();
      } else {
        Popup.showWarning("Gagal", "Gagal menambah pelanggan. Pastikan ID User valid.");
      }
    } catch (NumberFormatException e) {
      Popup.showWarning("Input Salah", "ID User harus berupa angka!");
    }
  }

  @FXML
  public void updatePelanggan() {
    if (selectedPelanggan == null) {
      Popup.showWarning("Peringatan", "Pilih pelanggan dari tabel terlebih dahulu!");
      return;
    }
    String nama = txtPlNama.getText().trim();
    String telp = txtPlTelp.getText().trim();
    String alamat = txtPlAlamat.getText().trim();

    Pelanggan p = new Pelanggan(selectedPelanggan.getIdPelanggan(), selectedPelanggan.getIdUser(), nama, telp, alamat);
    if (pelangganDAO.updatePelanggan(p)) {
      Popup.showInfo("Sukses", "Data pelanggan berhasil diperbarui.");
      resetFormPelanggan();
      loadPelanggan();
    }
  }

  @FXML
  public void hapusPelanggan() {
    if (selectedPelanggan == null) {
      Popup.showWarning("Peringatan", "Pilih pelanggan yang ingin dihapus!");
      return;
    }
    if (pelangganDAO.deletePelanggan(selectedPelanggan.getIdPelanggan())) {
      Popup.showInfo("Sukses", "Data pelanggan berhasil dihapus.");
      resetFormPelanggan();
      loadPelanggan();
    }
  }

  @FXML
  public void resetFormPelanggan() {
    selectedPelanggan = null;
    txtPlIdUser.clear();
    txtPlNama.clear();
    txtPlTelp.clear();
    txtPlAlamat.clear();
    tblPelanggan.getSelectionModel().clearSelection();
  }

  private void setupTabelTiket() {
    colTkId.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getIdTiket()));
    colTkNama.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNamaJenis()));
    colTkFaktor.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getFaktorHarga()));
    colTkFasilitas.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFasilitas()));

    tblTiket.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, val) -> {
      if (val != null) {
        selectedTiket = val;
        txtTkNama.setText(val.getNamaJenis());
        txtTkFaktor.setText(String.valueOf(val.getFaktorHarga()));
        txtTkFasilitas.setText(val.getFasilitas());
      }
    });
  }

  private void loadTiket() {
    tblTiket.setItems(FXCollections.observableArrayList(jenisTiketDAO.getAllJenisTiket()));
  }

  @FXML
  public void cariTiket() {
    String key = txtCariTiket.getText().trim();
    if (key.isEmpty()) {
      loadTiket();
    } else {
      tblTiket.setItems(FXCollections.observableArrayList(jenisTiketDAO.searchJenisTiket(key)));
    }
  }

  @FXML
  public void tambahTiket() {
    try {
      String nama = txtTkNama.getText().trim();
      double faktor = Double.parseDouble(txtTkFaktor.getText().trim());
      String fasilitas = txtTkFasilitas.getText().trim();

      if (nama.isEmpty()) {
        Popup.showWarning("Peringatan", "Nama jenis tiket wajib diisi!");
        return;
      }

      jenisTiketDAO.insertJenisTiket(new JenisTiket(0, nama, fasilitas, faktor, 0));
      Popup.showInfo("Sukses", "Jenis tiket berhasil ditambahkan.");
      resetFormTiket();
      loadTiket();
    } catch (NumberFormatException e) {
      Popup.showWarning("Input Salah", "Faktor harga harus berupa angka desimal (misal: 1.5)!");
    }
  }

  @FXML
  public void updateTiket() {
    if (selectedTiket == null) {
      Popup.showWarning("Peringatan", "Pilih jenis tiket dari tabel terlebih dahulu!");
      return;
    }
    try {
      String nama = txtTkNama.getText().trim();
      double faktor = Double.parseDouble(txtTkFaktor.getText().trim());
      String fasilitas = txtTkFasilitas.getText().trim();

      jenisTiketDAO.updateJenisTiket(new JenisTiket(selectedTiket.getIdTiket(), nama, fasilitas, faktor, 0));
      Popup.showInfo("Sukses", "Jenis tiket berhasil diperbarui.");
      resetFormTiket();
      loadTiket();
    } catch (NumberFormatException e) {
      Popup.showWarning("Input Salah", "Faktor harga harus berupa angka desimal!");
    }
  }

  @FXML
  public void hapusTiket() {
    if (selectedTiket == null) {
      Popup.showWarning("Peringatan", "Pilih jenis tiket yang ingin dihapus!");
      return;
    }
    jenisTiketDAO.deleteJenisTiket(selectedTiket.getIdTiket());
    Popup.showInfo("Sukses", "Jenis tiket berhasil dihapus.");
    resetFormTiket();
    loadTiket();
  }

  @FXML
  public void resetFormTiket() {
    selectedTiket = null;
    txtTkNama.clear();
    txtTkFaktor.clear();
    txtTkFasilitas.clear();
    tblTiket.getSelectionModel().clearSelection();
  }

  private void setupTabelJadwal() {
    colJdId.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getIdJadwal()));
    colJdNama.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNamaEvent()));
    colJdLokasi.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getLokasiEvent()));
    colJdTanggal.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTanggal()));
    colJdJam.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getJam()));
    colJdHarga.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getHargaDasar()));
    colJdFoto.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFoto()));

    colJdHarga.setCellFactory(col -> new TableCell<>() {
      @Override
      protected void updateItem(Double item, boolean empty) {
        super.updateItem(item, empty);
        setText(empty || item == null ? null : FormatRupiah.format(item));
      }
    });

    tblJadwal.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, val) -> {
      if (val != null) {
        selectedJadwal = val;
        txtJdNama.setText(val.getNamaEvent());
        txtJdLokasi.setText(val.getLokasiEvent());
        try {
          dpJdTanggal.setValue(LocalDate.parse(val.getTanggal()));
        } catch (Exception e) {
          dpJdTanggal.setValue(null);
        }
        txtJdJam.setText(val.getJam());
        txtJdHarga.setText(String.valueOf((long) val.getHargaDasar()));
        txtJdFoto.setText(val.getFoto());

        lblJadwalTerpilih.setText("Alokasi Kuota Tiket: " + val.getNamaEvent());
        loadJadwalTiket(val.getIdJadwal());
      }
    });
  }

  private void setupTabelJadwalTiket() {
    colJtIdTiket.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getIdTiket()));
    colJtNamaTiket.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNamaJenis()));
    colJtKuota.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getKuota()));
    colJtFasilitas.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFasilitas()));

    cbJadwalTiket.setCellFactory(lv -> new ListCell<>() {
      @Override
      protected void updateItem(JenisTiket item, boolean empty) {
        super.updateItem(item, empty);
        setText(empty || item == null ? null : item.getNamaJenis());
      }
    });
    cbJadwalTiket.setButtonCell(new ListCell<>() {
      @Override
      protected void updateItem(JenisTiket item, boolean empty) {
        super.updateItem(item, empty);
        setText(empty || item == null ? null : item.getNamaJenis());
      }
    });

    tblJadwalTiket.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, val) -> {
      if (val != null) {
        selectedJadwalTiket = val;
        txtJtKuota.setText(String.valueOf(val.getKuota()));
        for (JenisTiket item : cbJadwalTiket.getItems()) {
          if (item.getIdTiket() == val.getIdTiket()) {
            cbJadwalTiket.setValue(item);
            break;
          }
        }
      }
    });
  }

  private void loadJadwal() {
    tblJadwal.setItems(FXCollections.observableArrayList(jadwalDAO.getAllJadwal()));
  }

  private void loadJadwalTiket(int idJadwal) {
    tblJadwalTiket.setItems(FXCollections.observableArrayList(jenisTiketDAO.getAllJenisTiketByIdJadwal(idJadwal)));
  }

  @FXML
  public void simpanJadwalTiket() {
    if (selectedJadwal == null) {
      Popup.showWarning("Peringatan", "Pilih jadwal event di tabel atas terlebih dahulu!");
      return;
    }
    JenisTiket tiketDipilih = cbJadwalTiket.getValue();
    if (tiketDipilih == null) {
      Popup.showWarning("Peringatan", "Pilih jenis tiket terlebih dahulu!");
      return;
    }
    try {
      int kuota = Integer.parseInt(txtJtKuota.getText().trim());
      if (kuota < 0) {
        Popup.showWarning("Input Salah", "Kuota tidak boleh negatif!");
        return;
      }

      int idJadwalAktif = selectedJadwal.getIdJadwal();
      if (jenisTiketDAO.simpanKuotaJadwalTiket(idJadwalAktif, tiketDipilih.getIdTiket(), kuota)) {
        Popup.showInfo("Sukses", "Kuota tiket " + tiketDipilih.getNamaJenis() + " berhasil disimpan.");
        txtJtKuota.clear();
        cbJadwalTiket.setValue(null);
        selectedJadwalTiket = null;
        loadJadwalTiket(idJadwalAktif);
        loadJadwal();
      }
    } catch (NumberFormatException e) {
      Popup.showWarning("Input Salah", "Kuota harus berupa angka!");
    }
  }

  @FXML
  public void hapusJadwalTiket() {
    if (selectedJadwal == null || selectedJadwalTiket == null) {
      Popup.showWarning("Peringatan", "Pilih jadwal dan jenis tiket yang ingin dihapus!");
      return;
    }
    int idJadwalAktif = selectedJadwal.getIdJadwal();
    if (jenisTiketDAO.hapusJadwalTiket(idJadwalAktif, selectedJadwalTiket.getIdTiket())) {
      Popup.showInfo("Sukses", "Jenis tiket dihapus dari jadwal ini.");
      txtJtKuota.clear();
      cbJadwalTiket.setValue(null);
      selectedJadwalTiket = null;
      loadJadwalTiket(idJadwalAktif);
      loadJadwal();
    }
  }

  @FXML
  public void cariJadwal() {
    String key = txtCariJadwal.getText().trim();
    if (key.isEmpty()) {
      loadJadwal();
    } else {
      tblJadwal.setItems(FXCollections.observableArrayList(jadwalDAO.searchJadwal(key)));
    }
  }

  @FXML
  public void tambahJadwal() {
    try {
      String nama = txtJdNama.getText().trim();
      String lokasi = txtJdLokasi.getText().trim();
      String tanggal = dpJdTanggal.getValue() != null ? dpJdTanggal.getValue().toString() : "";
      String jam = txtJdJam.getText().trim();
      double harga = Double.parseDouble(txtJdHarga.getText().trim());
      String foto = txtJdFoto.getText().trim();

      if (foto.isEmpty()) {
        foto = "fotoKonser.png";
      }

      if (nama.isEmpty() || lokasi.isEmpty() || tanggal.isEmpty()) {
        Popup.showWarning("Peringatan", "Nama Event, Lokasi, dan Tanggal wajib diisi!");
        return;
      }

      jadwalDAO.insertJadwal(new Jadwal(0, nama, lokasi, tanggal, jam, harga, foto));
      Popup.showInfo("Sukses", "Jadwal event berhasil ditambahkan.");
      resetFormJadwal();
      loadJadwal();
    } catch (NumberFormatException e) {
      Popup.showWarning("Input Salah", "Harga Dasar harus berupa angka!");
    }
  }

  @FXML
  public void updateJadwal() {
    if (selectedJadwal == null) {
      Popup.showWarning("Peringatan", "Pilih jadwal dari tabel terlebih dahulu!");
      return;
    }
    try {
      String nama = txtJdNama.getText().trim();
      String lokasi = txtJdLokasi.getText().trim();
      String tanggal = dpJdTanggal.getValue() != null ? dpJdTanggal.getValue().toString() : selectedJadwal.getTanggal();
      String jam = txtJdJam.getText().trim();
      double harga = Double.parseDouble(txtJdHarga.getText().trim());
      String foto = txtJdFoto.getText().trim();

      if (foto.isEmpty()) {
        foto = "fotoKonser.png";
      }

      jadwalDAO.updateJadwal(
          new Jadwal(selectedJadwal.getIdJadwal(), nama, lokasi, tanggal, jam, harga,
              foto));
      Popup.showInfo("Sukses", "Jadwal event berhasil diperbarui.");
      resetFormJadwal();
      loadJadwal();
    } catch (NumberFormatException e) {
      Popup.showWarning("Input Salah", "Harga Dasar harus berupa angka!");
    }
  }

  @FXML
  public void hapusJadwal() {
    if (selectedJadwal == null) {
      Popup.showWarning("Peringatan", "Pilih jadwal yang ingin dihapus!");
      return;
    }

    if (jadwalDAO.deleteJadwal(selectedJadwal.getIdJadwal())) {
      Popup.showInfo("Sukses", "Jadwal event berhasil dihapus.");
      resetFormJadwal();
      loadJadwal();
    } else {
      Popup.showWarning(
          "Gagal Menghapus",
          "Jadwal tidak dapat dihapus karena masih memiliki data transaksi pemesanan.");
    }
  }

  @FXML
  public void resetFormJadwal() {
    selectedJadwal = null;
    selectedJadwalTiket = null;
    txtJdNama.clear();
    txtJdLokasi.clear();
    dpJdTanggal.setValue(null);
    txtJdJam.clear();
    txtJdHarga.clear();
    txtJdFoto.clear();
    txtJtKuota.clear();
    cbJadwalTiket.setValue(null);
    lblJadwalTerpilih.setText("Alokasi Kuota Tiket (Pilih jadwal di tabel atas)");
    tblJadwalTiket.getItems().clear();
    tblJadwal.getSelectionModel().clearSelection();
  }

  private void setupTabelLaporan() {
    colLpId.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getIdPemesanan()));
    colLpTanggal.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTanggalPemesanan()));
    colLpPelanggan.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNamaPelanggan()));
    colLpJadwal.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNamaJadwal()));
    colLpTiket.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNamaTiket()));
    colLpJumlah.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getJumlah()));
    colLpTotal.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getTotalHarga()));
    colLpStatus.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStatusPembayaran()));
    colLpMetode.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getMetodePembayaran()));

    colLpTotal.setCellFactory(col -> new TableCell<>() {
      @Override
      protected void updateItem(Double item, boolean empty) {
        super.updateItem(item, empty);
        setText(empty || item == null ? null : FormatRupiah.format(item));
      }
    });
  }

  @FXML
  public void filterLaporan() {
    if (dpLapMulai.getValue() == null || dpLapSelesai.getValue() == null) {
      Popup.showWarning("Peringatan", "Pilih tanggal mulai dan tanggal selesai terlebih dahulu!");
      return;
    }

    String mulai = dpLapMulai.getValue().toString();
    String selesai = dpLapSelesai.getValue().toString();

    List<Laporan> data = laporanDAO.getLaporanPenjualan(mulai, selesai, cbLapEvent.getValue());
    tblLaporan.setItems(FXCollections.observableArrayList(data));

    double total = data.stream().filter(l -> "Lunas".equals(l.getStatusPembayaran()))
        .mapToDouble(Laporan::getTotalHarga).sum();
    lblTotalPendapatan.setText(FormatRupiah.format(total));
  }

  @FXML
  public void logout() {
    try {
      UserSession.getSession().clearSession();
      Stage stage = (Stage) btnLogout.getScene().getWindow();
      Parent p = FXMLLoader.load(getClass().getResource("/com/pemesanantiket/view/authView.fxml"));

      Scene scene = new Scene(p);
      stage.setScene(scene);
      stage.setTitle("BeliTiketYuks");
      stage.setMaximized(false);
      stage.setMaximized(true);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @FXML
  public void pilihFotoJadwal() {
    javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
    fileChooser.setTitle("Pilih Poster Event");
    fileChooser.getExtensionFilters().addAll(
        new javafx.stage.FileChooser.ExtensionFilter("File Gambar", "*.png", "*.jpg", "*.jpeg"));

    File fileDipilih = fileChooser.showOpenDialog(txtJdFoto.getScene().getWindow());
    if (fileDipilih != null) {
      try {
        String namaFileTersimpan = ImageHelper.simpanFotoEvent(fileDipilih);
        txtJdFoto.setText(namaFileTersimpan);
      } catch (Exception e) {
        e.printStackTrace();
        Popup.showWarning("Gagal Upload", "Gagal menyalin file gambar: " + e.getMessage());
      }
    }
  }
}