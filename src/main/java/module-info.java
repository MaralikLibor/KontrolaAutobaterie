module maraliklibor.kontrolaautobaterie {
    requires javafx.controls;
    requires javafx.fxml;


    opens maraliklibor.kontrolaautobaterie to javafx.fxml;
    exports maraliklibor.kontrolaautobaterie;
}