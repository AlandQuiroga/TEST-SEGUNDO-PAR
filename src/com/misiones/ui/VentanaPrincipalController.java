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
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;

/**
 * Controlador de la vista VentanaPrincipal.fxml (diseñada con Scene Builder).
 */
public class VentanaPrincipalController {

    private static final String TRIPULADA = "Tripulada";
    private static final String NO_TRIPULADA = "No tripulada";

    @FXML
    private TableView<Mision> tabla;
    @FXML
    private TableColumn<Mision, String> colId;
    @FXML
    private TableColumn<Mision, String> colTipo;
    @FXML
    private TableColumn<Mision, String> colNombre;
    @FXML
    private TableColumn<Mision, String> colDestino;
    @FXML
    private TableColumn<Mision, String> colPresupuesto;
    @FXML
    private TableColumn<Mision, String> colDuracion;
    @FXML
    private TableColumn<Mision, String> colAgencia;
    @FXML
    private TableColumn<Mision, String> colDetalle;

    @FXML
    private TextField txtId;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtDestino;
    @FXML
    private TextField txtPresupuesto;
    @FXML
    private TextField txtDuracion;
    @FXML
    private ComboBox<Agencia> cmbAgencia;
    @FXML
    private ComboBox<String> cmbTipo;
    @FXML
    private Label lblEspecifico;
    @FXML
    private TextField txtAstronautas;
    @FXML
    private ComboBox<TipoDispositivo> cmbDispositivo;

    private final ObservableList<Mision> datos = FXCollections.observableArrayList();

    private MisionServicio servicio;
    private Exportador<Mision> exportador;
    private Path archivoAltoPresupuesto;
    private Mision seleccionada;

    /**
     * Llamado automáticamente por el FXMLLoader luego de inyectar los campos @FXML.
     */
    @FXML
    private void initialize() {
        tabla.setItems(datos);
        configurarColumna(colId, m -> String.valueOf(m.getIdMision()));
        configurarColumna(colTipo, Mision::getTipo);
        configurarColumna(colNombre, Mision::getNombre);
        configurarColumna(colDestino, Mision::getDestino);
        configurarColumna(colPresupuesto, m -> String.format(Locale.US, "%,.2f", m.getPresupuesto()));
        configurarColumna(colDuracion, m -> String.valueOf(m.getDuracionDias()));
        configurarColumna(colAgencia, m -> m.getAgencia().getNombre());
        configurarColumna(colDetalle, Mision::getDetalleEspecifico);
        tabla.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> {
            if (actual != null) {
                cargarEnFormulario(actual);
            }
        });

        cmbDispositivo.setItems(FXCollections.observableArrayList(TipoDispositivo.values()));
        cmbTipo.getSelectionModel().selectFirst();
        actualizarCamposEspecificos();
    }

    /**
     * Recibe las dependencias de la aplicación (se llama desde App luego de cargar el FXML).
     */
    public void inicializar(MisionServicio servicio, Exportador<Mision> exportador, Path archivoAltoPresupuesto,
                            List<Agencia> agencias) {
        this.servicio = servicio;
        this.exportador = exportador;
        this.archivoAltoPresupuesto = archivoAltoPresupuesto;
        cmbAgencia.setItems(FXCollections.observableArrayList(agencias));
        refrescarTabla();
    }

    private void configurarColumna(TableColumn<Mision, String> columna, Function<Mision, String> extractor) {
        columna.setCellValueFactory(celda -> new SimpleStringProperty(extractor.apply(celda.getValue())));
    }

    @FXML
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

    @FXML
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

    @FXML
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

    @FXML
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

    @FXML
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

    @FXML
    private void guardarConAviso() {
        guardar(true);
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

    @FXML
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

    @FXML
    private void verAltoPresupuesto() {
        try {
            String contenido = exportador.leer(archivoAltoPresupuesto);
            VentanaTextoController.mostrar("Misiones de alto presupuesto", contenido.trim().isEmpty()
                    ? "No hay misiones con presupuesto superior a USD 100.000.000."
                    : contenido);
        } catch (MisionException e) {
            Alertas.error("Misiones de alto presupuesto", e.getMessage());
        }
    }

    @FXML
    private void verPresupuestoTotal() {
        VentanaPresupuestoTotalController.mostrar(servicio.presupuestoTotal(), servicio.listar().size());
    }
}
