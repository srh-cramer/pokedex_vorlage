package com.cramer.pokedex_vorlage.view;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;

public class PokedexViewController implements NavigableViewController {

    private ViewManager viewManager;

    @FXML
    private FlowPane pokemonContainer;

    // Vorläufige Beispieldaten
    private final String[][] pokemonList = {
            {"1", "Bisasam", "Pflanze / Gift"},
            {"4", "Glumanda", "Feuer"},
            {"7", "Schiggy", "Wasser"},
            {"25", "Pikachu", "Elektro"},
            {"39", "Pummeluff", "Normal / Fee"},
            {"52", "Mauzi", "Normal"},
            {"133", "Evoli", "Normal"},
            {"143", "Relaxo", "Normal"},
            {"150", "Mewtu", "Psycho"}
    };

    @FXML
    public void initialize() {
        for (String[] pokemonData : pokemonList) {
            Button pokemonTile = createPokemonTile(pokemonData);
            pokemonContainer.getChildren().add(pokemonTile);
        }
    }

    private Button createPokemonTile(String[] pokemonData){
        int id = Integer.parseInt(pokemonData[0]);
        String name = pokemonData[1];
        String type = pokemonData[2];

        Button pokemonTile = new Button(
                String.format("#%03d%n%s", id, name)
        );

        pokemonTile.setPrefSize(150, 100);

        pokemonTile.setStyle(
                "-fx-font-size: 15px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-color: #f0f3f6;" +
                        "-fx-background-radius: 10;" +
                        "-fx-border-color: #d7dce2;" +
                        "-fx-border-radius: 10;" +
                        "-fx-cursor: hand;"
        );

        pokemonTile.setOnAction(event ->
                showPokemonDetails(name, type)
        );

        return pokemonTile;
    }

    @Override
    public void setViewManager(ViewManager viewManager) {
        this.viewManager = viewManager;
    }

    @FXML
    private void showPokemonDetails(String name, String type) {
        DetailViewController controller = viewManager.showView(ViewType.DETAIL, DetailViewController.class);
        controller.setPokemon(name, type);
    }
}