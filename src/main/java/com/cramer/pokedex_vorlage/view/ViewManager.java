package com.cramer.pokedex_vorlage.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import java.io.IOException;

/**
 * Verwaltet den View-Management und das Laden von FXML-Views.
 * Ist verantwortlich für das Wechseln zwischen verschiedenen Ansichten
 * und den Zugriff auf die entsprechenden Controller.
 */
public class ViewManager {

    private final Scene scene;

    public ViewManager(Scene scene) {
        this.scene = scene;
    }

    /**
     * Zeigt eine View basierend auf dem ViewType an.
     * Lädt die entsprechende FXML-Datei, ermittelt den zugehörigen Controller und setzt die View der bestehenden Scene.
     * Generische Methode:
     *      - Schreibweise: <T> deklariert einen Typ-Parameter, T ist Rückgabetyp der Methode
     *      - T wird beim Methodenaufruf bestimmt
     *      - mögliche Rückgabewerte hier: PokedexViewController, DetailViewController
     *
     * @param type Der Typ der anzuzeigenden View
     * @param controllerType Klassenreferenz des erwarteten ViewControllers
     *                       Mögliche Werte hier: DetailViewController.class, PokedexViewController.class
     *                       Schreibweise: Class<T> repräsentiert Klassenreferenz
     * @return Den Controller der geladenen View als Typ T
     * @throws RuntimeException wenn die FXML-Datei nicht geladen werden kann
     */
    public <T> T showView(ViewType type, Class<T> controllerType) {

        try {
            // Pfad aus Enum ViewType für FXML-Datei verwenden
            FXMLLoader loader = new FXMLLoader(getClass().getResource(type.getPath()));

            Parent view = loader.load();
            Object controller = loader.getController();

            // hier geben wir jedem Controller diesen ViewManager als Attribut mit
            if (controller instanceof NavigableViewController navigable) {
                navigable.setViewManager(this);
            }

            scene.setRoot(view);

            return controllerType.cast(controller);

        } catch (IOException e) {
            throw new RuntimeException("View konnte nicht geladen werden: " + type, e);
        }
    }
}