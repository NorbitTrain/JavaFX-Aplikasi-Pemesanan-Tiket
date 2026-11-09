module com.pemesanantiket {
    requires transitive javafx.graphics;
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.pemesanantiket.controller to javafx.fxml;

    exports com.pemesanantiket;
}