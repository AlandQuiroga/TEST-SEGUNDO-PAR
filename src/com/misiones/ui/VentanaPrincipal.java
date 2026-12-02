package com.misiones.ui;

import com.misiones.excepciones.MisionException;
import com.misiones.excepciones.ValidacionException;
import com.misiones.modelo.Agencia;
import com.misiones.modelo.Mision;
import com.misiones.modelo.MisionNoTripulada;
import com.misiones.modelo.MisionTripulada;
import com.misiones.modelo.TipoDispositivo;
import com.misiones.servicio.Exportador;
import com.misiones.servicio.MisionServicio;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.nio.file.Path;
import java.util.List;
import java.util.function.Function;

public class VentanaPrincipal {

    private static final String TRIPULADA = "Tripulada";
    private static final String NO_TRIPULADA = "No tripulada";

    private final MisionServicio servicio;
    private final Exportador<Mision> exportador;
    private final Path archivoAltoPresupuesto;

    private final ObservableList<Mision> datos = FXCollections.observableArrayList();
    private final TableView<Mision> tabla = new TableView<>(datos);

    private final TextField txtId = new TextField();
    private final TextField txtNombre = new TextField();
    private final TextField txtDestino = new TextField();
    private final TextField txtPresupuesto = new TextField();
    private final TextField txtDuracion = new TextField();
    private final ComboBox<Agencia> cmbAgencia = new ComboBox<>();
    private final ComboBox<String> cmbTipo = new ComboBox<>();
    private final Label lblEspecifico = new Label();
    private final TextField txtAstronautas = new TextField();
    private final ComboBox<TipoDispositivo> cmbDispositivo = new ComboBox<>();

    private Mision seleccionada;

    public VentanaPrincipal(MisionServicio servicio, Exportador<Mision> exportador, Path archivoAltoPresupuesto,
                            List<Agencia> agencias) {
        this.servicio = servicio;
        this.exportador = exportador;
        this.archivoAltoPresupuesto = archivoAltoPresupuesto;
        cmbAgencia.setItems(FXCollections.observableArrayList(agencias));
        cmbTipo.setItems(FXCollections.observableArrayList(TRIPULADA, NO_TRIPULADA));
        cmbDispositivo.setItems(FXCollections.observableArrayList(TipoDispositivo.values()));
        configurarTabla();
        cmbTipo.setOnAction(e -> actualizarCamposEspecificos());
        cmbTipo.getSelectionModel().selectFirst();
        actualizarCamposEspecificos();
        refrescarTabla();
    }

    public BorderPane crearVista() {
        BorderPane raiz = new BorderPane();
        raiz.setPadding(new Insets(10));
        raiz.setLeft(crearFormulario());
        raiz.setCenter(tabla);
        BorderPane.setMargin(tabla, new Insets(0, 0, 0, 10));
        raiz.setBottom(crearBotonesInferiores());
        return raiz;
    }

    private VBox crearFormulario() {
        GridPane grilla = new GridPane();
        grilla.setHgap(8);
        grilla.setVgap(8);
        int fila = 0;
        grilla.addRow(fila++, new Label("ID misión:"), txtId);
        grilla.addRow(fila++, new Label("Nombre:"), txtNombre);
        grilla.addRow(fila++, new Label("Destino:"), txtDestino);
        grilla.addRow(fila++, new Label("Presupuesto (USD):"), txtPresupuesto);
        grilla.addRow(fila++, new Label("Duración (días):"), txtDuracion);
        grilla.addRow(fila++, new Label("Agencia:"), cmbAgencia);
        grilla.addRow(fila++, new Label("Tipo de misión:"), cmbTipo);
        grilla.addRow(fila++, lblEspecifico, txtAstronautas);
        grilla.add(cmbDispositivo, 1, fila - 1);
        cmbAgencia.setMaxWidth(Double.MAX_VALUE);
        cmbTipo.setMaxWidth(Double.MAX_VALUE);
        cmbDispositivo.setMaxWidth(Double.MAX_VALUE);

        Button btnAgregar = new Button("Agregar");
        btnAgregar.setOnAction(e -> agregar());
        Button btnModificar = new Button("Modificar");
        btnModificar.setOnAction(e -> modificar());
        Button btnEliminar = new Button("Eliminar");
        btnEliminar.setOnAction(e -> eliminar());
        Button btnLimpiar = new Button("Limpiar");
        btnLimpiar.setOnAction(e -> limpiarFormulario());
        HBox botones = new HBox(8, btnAgregar, btnModificar, btnEliminar, btnLimpiar);

        VBox formulario = new VBox(15, grilla, botones);
        formulario.setPadding(new Insets(5));
        formulario.setPrefWidth(340);
        return formulario;
    }

    private HBox crearBotonesInferiores() {
        Button btnGuardar = new Button("Guardar misiones");
        btnGuardar.setOnAction(e -> guardar(true));
        Button btnExportar = new Button("Exportar misiones de alto presupuesto");
        btnExportar.setOnAction(e -> exportar());
        Button btnVerAlto = new Button("Ver misiones de alto presupuesto");
        btnVerAlto.setOnAction(e -> verAltoPresupuesto());
        Button btnVerTotal = new Button("Ver presupuesto total");
        btnVerTotal.setOnAction(e -> VentanaPresupuestoTotal.mostrar(servicio.presupuestoTotal(), servicio.listar().size()));
        HBox caja = new HBox(10, btnGuardar, btnExportar, btnVerAlto, btnVerTotal);
        caja.setPadding(new Insets(10, 0, 0, 0));
        return caja;
    }

    private void configurarTabla() {
        tabla.getColumns().add(columna("ID", m -> String.valueOf(m.getIdMision())));
        tabla.getColumns().add(columna("Tipo", Mision::getTipo));
        tabla.getColumns().add(columna("Nombre", Mision::getNombre));
        tabla.getColumns().add(columna("Destino", Mision::getDestino));
        tabla.getColumns().add(columna("Presupuesto (USD)", m -> String.format(java.util.Locale.US, "%,.2f", m.getPresupuesto())));
        tabla.getColumns().add(columna("Duración (días)", m -> String.valueOf(m.getDuracionDias())));
        tabla.getColumns().add(columna("Agencia", m -> m.getAgencia().getNombre()));
        tabla.getColumns().add(columna("Detalle", Mision::getDetalleEspecifico));
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tabla.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> {
            if (actual != null) {
                cargarEnFormulario(actual);
            }
        });
    }

    private TableColumn<Mision, String> columna(String titulo, Function<Mision, String> extractor) {
        TableColumn<Mision, String> col = new TableColumn<>(titulo);
        col.setCellValueFactory(celda -> new SimpleStringProperty(extractor.apply(celda.getValue())));
        return col;
    }

    private void actualizarCamposEspecificos() {
        boolean tripulada = TRIPULADA.equals(cmbTipo.getValue());
        lblEspecifico.setText(tripulada ? "Astronautas:" : "Dispositivo:");
        txtAstronautas.setVisible(tripulada);
        txtAstronautas.setManaged(tripulada);
        cmbDispositivo.setVisible(!tripulada);
        cmbDispositivo.setManaged(!tripulada);
    }

    private void cargarEnFormulario(Mision mision) {
        seleccionada = mision;
        txtId.setText(String.valueOf(mision.getIdMision()));
        txtId.setDisable(true);
        txtNombre.setText(mision.getNombre());
        txtDestino.setText(mision.getDestino());
        txtPresupuesto.setText(String.valueOf(mision.getPresupuesto()));
        txtDuracion.setText(String.valueOf(mision.getDuracionDias()));
        cmbAgencia.setValue(mision.getAgencia());
        if (mision instanceof MisionTripulada) {
            cmbTipo.setValue(TRIPULADA);
            txtAstronautas.setText(String.valueOf(((MisionTripulada) mision).getCantidadAstronautas()));
            cmbDispositivo.setValue(null);
        } else if (mision instanceof MisionNoTripulada) {
            cmbTipo.setValue(NO_TRIPULADA);
            cmbDispositivo.setValue(((MisionNoTripulada) mision).getTipoDispositivo());
            txtAstronautas.clear();
        }
        actualizarCamposEspecificos();
    }

    private void limpiarFormulario() {
        seleccionada = null;
        tabla.getSelectionModel().clearSelection();
        txtId.clear();
        txtId.setDisable(false);
        txtNombre.clear();
        txtDestino.clear();
        txtPresupuesto.clear();
        txtDuracion.clear();
        txtAstronautas.clear();
        cmbAgencia.setValue(null);
        cmbDispositivo.setValue(null);
        cmbTipo.getSelectionModel().selectFirst();
        actualizarCamposEspecificos();
    }

    private void refrescarTabla() {
        datos.setAll(servicio.listar());
    }

    private int leerEntero(TextField campo, String nombre) throws ValidacionException {
        try {
            return Integer.parseInt(campo.getText().trim());
        } catch (NumberFormatException e) {
            throw new ValidacionException("El campo \"" + nombre + "\" debe ser un número entero");
        }
    }

    private double leerDecimal(TextField campo, String nombre) throws ValidacionException {
        try {
            return Double.parseDouble(campo.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new ValidacionException("El campo \"" + nombre + "\" debe ser un número");
        }
    }

    private Mision construirMision(int id) throws ValidacionException {
        String nombre = txtNombre.getText().trim();
        String destino = txtDestino.getText().trim();
        double presupuesto = leerDecimal(txtPresupuesto, "Presupuesto");
        int duracion = leerEntero(txtDuracion, "Duración");
        Agencia agencia = cmbAgencia.getValue();
        if (TRIPULADA.equals(cmbTipo.getValue())) {
            int astronautas = leerEntero(txtAstronautas, "Astronautas");
            return new MisionTripulada(id, nombre, destino, presupuesto, duracion, agencia, astronautas);
        }
        return new MisionNoTripulada(id, nombre, destino, presupuesto, duracion, agencia, cmbDispositivo.getValue());
    }

    private void agregar() {
        try {
            Mision mision = construirMision(leerEntero(txtId, "ID misión"));
            servicio.agregar(mision);
            refrescarTabla();
            guardar(false);
            limpiarFormulario();
            Alertas.informar("Misión agregada", "La misión se agregó correctamente.");
        } catch (MisionException e) {
            Alertas.error("No se pudo agregar", e.getMessage());
        }
    }

    private void modificar() {
        if (seleccionada == null) {
            Alertas.error("Modificar misión", "Seleccione una misión de la tabla para modificarla.");
            return;
        }
        try {
            Mision mision = construirMision(seleccionada.getIdMision());
            servicio.modificar(mision);
            refrescarTabla();
            guardar(false);
            limpiarFormulario();
            Alertas.informar("Misión modificada", "La misión se modificó correctamente.");
        } catch (MisionException e) {
            Alertas.error("No se pudo modificar", e.getMessage());
        }
    }

    private void eliminar() {
        if (seleccionada == null) {
            Alertas.error("Eliminar misión", "Seleccione una misión de la tabla para eliminarla.");
            return;
        }
        if (!Alertas.confirmar("Eliminar misión", "¿Desea eliminar la siguiente misión?\n\n" + seleccionada.describir())) {
            return;
        }
        try {
            servicio.eliminar(seleccionada.getIdMision());
            refrescarTabla();
            guardar(false);
            limpiarFormulario();
        } catch (MisionException e) {
            Alertas.error("No se pudo eliminar", e.getMessage());
        }
    }

    public void guardar(boolean avisar) {
        try {
            servicio.guardar();
            if (avisar) {
                Alertas.informar("Guardado", "Las misiones se guardaron correctamente.");
            }
        } catch (MisionException e) {
            Alertas.error("No se pudo guardar", e.getMessage());
        }
    }

    private void exportar() {
        try {
            List<Mision> altas = servicio.listarAltoPresupuesto();
            exportador.exportar(altas, archivoAltoPresupuesto);
            Alertas.informar("Exportación", "Se exportaron " + altas.size() + " misiones a "
                    + archivoAltoPresupuesto.toAbsolutePath());
        } catch (MisionException e) {
            Alertas.error("No se pudo exportar", e.getMessage());
        }
    }

    private void verAltoPresupuesto() {
        try {
            String contenido = exportador.leer(archivoAltoPresupuesto);
            VentanaTexto.mostrar("Misiones de alto presupuesto", contenido.trim().isEmpty()
                    ? "No hay misiones con presupuesto superior a USD 100.000.000."
                    : contenido);
        } catch (MisionException e) {
            Alertas.error("Misiones de alto presupuesto", e.getMessage());
        }
    }
}
