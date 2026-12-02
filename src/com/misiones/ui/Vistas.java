package com.misiones.ui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.UncheckedIOException;

/**
 * Carga las vistas definidas en archivos FXML (editables con Scene Builder).
 */
final class Vistas {

    private Vistas() {
    }

    /**
     * Carga el FXML indicado y devuelve el loader ya cargado, para poder
     * obtener tanto la raíz ({@link FXMLLoader#getRoot()}) como el controlador
     * ({@link FXMLLoader#getController()}).
     */
    static FXMLLoader cargar(String archivoFxml) {
        FXMLLoader loader = new FXMLLoader(Vistas.class.getResource(archivoFxml));
        try {
            loader.load();
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo cargar la vista " + archivoFxml, e);
        }
        return loader;
    }

    /**
     * Abre una nueva ventana con la raíz del loader indicado.
     */
    static void abrirVentana(FXMLLoader loader, String titulo) {
        Stage ventana = new Stage();
        ventana.setTitle(titulo);
        ventana.setScene(new Scene((Parent) loader.getRoot()));
        ventana.show();
    }
}
