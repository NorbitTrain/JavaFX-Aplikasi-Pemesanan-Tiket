package com.pemesanantiket.Utils;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import javafx.scene.image.Image;

public class ImageHelper {

  private static final String RESOURCE_PATH = "/com/pemesanantiket/images/event/";
  private static final String SRC_DIR = "src/main/resources/com/pemesanantiket/images/event/";
  private static final String TARGET_DIR = "target/classes/com/pemesanantiket/images/event/";
  private static final String DEFAULT_FOTO = "fotoKonser.png";

  public static String simpanFotoEvent(File fileSumber) throws Exception {
    if (fileSumber == null) {
      return DEFAULT_FOTO;
    }

    String namaFile = System.currentTimeMillis() + "_" + fileSumber.getName().replaceAll("\\s+", "_");

    Path pathSrc = Paths.get(SRC_DIR, namaFile);
    Files.createDirectories(pathSrc.getParent());
    Files.copy(fileSumber.toPath(), pathSrc, StandardCopyOption.REPLACE_EXISTING);

    Path pathTarget = Paths.get(TARGET_DIR, namaFile);
    if (Files.exists(pathTarget.getParent())) {
      Files.copy(fileSumber.toPath(), pathTarget, StandardCopyOption.REPLACE_EXISTING);
    }

    return namaFile;
  }

  public static Image loadFotoEvent(String namaFile) {
    String fileTarget = (namaFile == null || namaFile.trim().isEmpty()) ? DEFAULT_FOTO : namaFile.trim();

    File fileLokal = new File(SRC_DIR + fileTarget);
    if (fileLokal.exists()) {
      return new Image(fileLokal.toURI().toString());
    }

    InputStream is = ImageHelper.class.getResourceAsStream(RESOURCE_PATH + fileTarget);
    if (is != null) {
      return new Image(is);
    }

    InputStream fallback = ImageHelper.class.getResourceAsStream(RESOURCE_PATH + DEFAULT_FOTO);
    if (fallback != null) {
      return new Image(fallback);
    }

    return null;
  }
}