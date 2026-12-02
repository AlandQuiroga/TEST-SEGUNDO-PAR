package com.misiones.ui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.TextArea;

/**
 * Controlador de la vista VentanaTexto.fxml.
 */
public class VentanaTextoController {

    @FXML
    private TextArea txtContenido;

    static void mostrar(String titulo, String contenido) {
        FXMLLoader loader = Vistas.cargar("VentanaTexto.fxml");
        VentanaTextoController controlador = loader.getController();
        controlador.setContenido(contenido);
        Vistas.abrirVentana(loader, titulo);
    }

    void setContenido(String contenido) {
        txtContenido.setText(contenido);
    }
}
