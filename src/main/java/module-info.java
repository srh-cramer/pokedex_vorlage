module com.cramer.pokedex_vorlage {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens com.cramer.pokedex_vorlage to javafx.fxml;
    exports com.cramer.pokedex_vorlage;

    opens com.cramer.pokedex_vorlage.view to javafx.fxml;
    exports com.cramer.pokedex_vorlage.view;

}