package com.cramer.pokedex_vorlage;

import com.cramer.pokedex_vorlage.view.PokedexViewController;
import com.cramer.pokedex_vorlage.view.ViewManager;
import com.cramer.pokedex_vorlage.view.ViewType;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class Application extends javafx.application.Application {

    @Override
    public void start(Stage stage) {

        Scene scene = new Scene(new Pane(), 900, 650);

        ViewManager viewManager = new ViewManager(scene);
        viewManager.showView(ViewType.POKEDEX, PokedexViewController.class);

        stage.setTitle("Pokédex");
        stage.setScene(scene);
        stage.show();
    }
}
