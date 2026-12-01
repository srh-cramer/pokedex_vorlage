package com.cramer.pokedex_vorlage.view;

public enum ViewType {

    POKEDEX("/com/cramer/pokedex_vorlage/pokedex-view.fxml"),
    DETAIL("/com/cramer/pokedex_vorlage/detail-view.fxml");

    private final String path;

    ViewType(String path) {
        this.path = path;
    }

    public String getPath() {
        return path;
    }
}

