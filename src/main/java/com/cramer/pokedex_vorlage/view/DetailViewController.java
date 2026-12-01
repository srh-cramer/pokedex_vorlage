package com.cramer.pokedex_vorlage.view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DetailViewController implements NavigableViewController {

    @FXML
    private Label nameLabel;

    @FXML
    private Label typeLabel;

    private ViewManager viewManager;

    @Override
    public void setViewManager(ViewManager viewManager) {
        this.viewManager = viewManager;
    }

    @FXML
    private void showPokedex() {
        viewManager.showView(ViewType.POKEDEX, PokedexViewController.class);
    }

    public void setPokemon(String name, String type) {
        nameLabel.setText(name);
        typeLabel.setText(type);
    }
}

