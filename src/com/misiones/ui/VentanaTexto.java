package com.misiones.ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

final class VentanaTexto {

    private VentanaTexto() {
    }

    static void mostrar(String titulo, String contenido) {
        TextArea area = new TextArea(contenido);
        area.setEditable(false);
        area.setWrapText(true);
        BorderPane raiz = new BorderPane(area);
        raiz.setPadding(new Insets(10));
        Stage ventana = new Stage();
        ventana.setTitle(titulo);
        ventana.setScene(new Scene(raiz, 900, 400));
        ventana.show();
    }
}
