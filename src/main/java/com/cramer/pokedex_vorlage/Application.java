package com.cramer.pokedex_vorlage;

import com.cramer.pokedex_vorlage.controller.DetailController;
import com.cramer.pokedex_vorlage.controller.PokedexController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class PokedexApplication extends Application {

    private Stage stage;

    private Parent overviewView;
    private Parent detailView;

    private PokedexController pokedexController;
    private DetailController detailController;


    @Override
    public void start(Stage stage) throws IOException {

        this.stage = stage;

        // Übersicht laden
        FXMLLoader overviewLoader = new FXMLLoader(
                getClass().getResource("/com/cramer/pokedex_vorlage/main-view.fxml")
        );

        overviewView = overviewLoader.load();
        pokedexController = overviewLoader.getController();

        // Detailansicht laden
        FXMLLoader detailLoader = new FXMLLoader(
                getClass().getResource("/com/cramer/pokedex_vorlage/detail-view.fxml")
        );

        detailView = detailLoader.load();
        detailController = detailLoader.getController();

        // Controller miteinander verbinden
        pokedexController.setApplication(this);
        detailController.setApplication(this);

        Scene scene = new Scene(overviewView, 900, 650);

        stage.setScene(scene);
        stage.setTitle("PokéDex");
        stage.show();
    }

    public void showOverview() {
        stage.getScene().setRoot(overviewView);
    }

    public void showPokemonDetails(String name, String type) {
        detailController.setPokemon(name, type);
        stage.getScene().setRoot(detailView);
    }
}
