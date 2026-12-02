package com.misiones.ui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;

import java.util.Locale;

/**
 * Controlador de la vista VentanaPresupuestoTotal.fxml.
 */
public class VentanaPresupuestoTotalController {

    @FXML
    private Label lblMonto;

    @FXML
    private Label lblCantidad;

    static void mostrar(double total, int cantidadMisiones) {
        FXMLLoader loader = Vistas.cargar("VentanaPresupuestoTotal.fxml");
        VentanaPresupuestoTotalController controlador = loader.getController();
        controlador.setDatos(total, cantidadMisiones);
        Vistas.abrirVentana(loader, "Presupuesto total");
    }

    void setDatos(double total, int cantidadMisiones) {
        lblMonto.setText(String.format(Locale.US, "USD %,.2f", total));
        lblCantidad.setText("Misiones registradas: " + cantidadMisiones);
    }
}
