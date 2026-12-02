package com.misiones.ui;

import com.misiones.excepciones.PersistenciaException;
import com.misiones.modelo.Agencia;
import com.misiones.modelo.Mision;
import com.misiones.persistencia.CargadorAgencias;
import com.misiones.persistencia.CargadorAgenciasJson;
import com.misiones.persistencia.Persistidor;
import com.misiones.persistencia.PersistidorBinario;
import com.misiones.repositorio.MisionRepositorio;
import com.misiones.servicio.Exportador;
import com.misiones.servicio.ExportadorMisionesTxt;
import com.misiones.servicio.MisionServicio;
import com.misiones.validacion.MisionValidador;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class App extends Application {

    private static final Path ARCHIVO_MISIONES = Paths.get("datos", "misiones.bin");
    private static final Path ARCHIVO_ALTO_PRESUPUESTO = Paths.get("datos", "misiones_alto_presupuesto.txt");

    @Override
    public void start(Stage escenario) {
        CargadorAgencias cargadorAgencias = new CargadorAgenciasJson("/agencias.json");
        List<Agencia> agencias = new ArrayList<>();
        try {
            agencias.addAll(cargadorAgencias.cargar());
        } catch (PersistenciaException e) {
            Alertas.error("Error al cargar agencias", e.getMessage());
        }

        Persistidor<Mision> persistidor = new PersistidorBinario<>(ARCHIVO_MISIONES);
        MisionServicio servicio = new MisionServicio(new MisionRepositorio(), persistidor, new MisionValidador());
        try {
            servicio.cargar();
        } catch (PersistenciaException e) {
            Alertas.error("Error al recuperar misiones", e.getMessage());
        }

        Exportador<Mision> exportador = new ExportadorMisionesTxt();
        FXMLLoader loader = Vistas.cargar("VentanaPrincipal.fxml");
        VentanaPrincipalController principal = loader.getController();
        principal.inicializar(servicio, exportador, ARCHIVO_ALTO_PRESUPUESTO, agencias);

        escenario.setTitle("Sistema de Gestión de Misiones Espaciales");
        escenario.setScene(new Scene((Parent) loader.getRoot()));
        escenario.setOnCloseRequest(e -> principal.guardar(false));
        escenario.show();
    }
}
