package com.misiones.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Locale;

final class VentanaPresupuestoTotal {

    private VentanaPresupuestoTotal() {
    }

    static void mostrar(double total, int cantidadMisiones) {
        Label titulo = new Label("Presupuesto total de las misiones registradas");
        titulo.setStyle("-fx-font-size: 14px;");
        Label monto = new Label(String.format(Locale.US, "USD %,.2f", total));
        monto.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");
        Label cantidad = new Label("Misiones registradas: " + cantidadMisiones);

        VBox raiz = new VBox(15, titulo, monto, cantidad);
        raiz.setAlignment(Pos.CENTER);
        raiz.setPadding(new Insets(25));

        Stage ventana = new Stage();
        ventana.setTitle("Presupuesto total");
        ventana.setScene(new Scene(raiz, 480, 220));
        ventana.show();
    }
}
