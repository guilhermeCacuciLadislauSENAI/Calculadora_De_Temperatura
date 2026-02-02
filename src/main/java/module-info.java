module com.example.calculadoratemperatura {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.calculadoratemperatura to javafx.fxml;
    exports com.example.calculadoratemperatura;
}