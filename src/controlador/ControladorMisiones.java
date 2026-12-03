package controlador;
import entidades.*;
import persistencia.*;
import excepciones.MisionExistenteException;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ControladorMisiones {
    @FXML private TextField id, nombre, destino, presupuesto, duracion, astronautas;
    @FXML private ComboBox<Agencia> agencia;
    @FXML private ComboBox<TipoDispositivo> dispositivo;
    @FXML private RadioButton tripulada, noTripulada;
    @FXML private ListView<MisionEspecial> lista;
    private GestorMisiones gestor = new GestorMisiones();
    private boolean listo;
    @FXML private void initialize() {
        dispositivo.getItems().setAll(TipoDispositivo.values());
        try {
            agencia.getItems().setAll(CargadorAgencias.cargar());
            gestor.cargar();
            listo = true;
            actualizar();
        } catch (IOException | ClassNotFoundException | NumberFormatException e) { error(e.getMessage()); }
        cambiarTipo();
    }
    @FXML private void cambiarTipo() {
        astronautas.setDisable(!tripulada.isSelected());
        dispositivo.setDisable(tripulada.isSelected());
    }
    private MisionEspecial leer(int codigo) {
        double p = Double.parseDouble(presupuesto.getText().trim().replace(',', '.'));
        int d = Integer.parseInt(duracion.getText().trim());
        if (codigo <= 0 || nombre.getText().trim().isEmpty() || destino.getText().trim().isEmpty() || !Double.isFinite(p) || p <= 0 || d <= 0 || agencia.getValue() == null) throw new IllegalArgumentException("Completá los datos con valores válidos");
        if (tripulada.isSelected()) {
            int a = Integer.parseInt(astronautas.getText().trim());
            if (a <= 0) throw new IllegalArgumentException("La cantidad de astronautas debe ser mayor a cero");
            return new MisionTripulada(codigo, nombre.getText().trim(), destino.getText().trim(), p, d, agencia.getValue(), a);
        }
        if (dispositivo.getValue() == null) throw new IllegalArgumentException("Seleccioná un tipo de dispositivo");
        return new MisionNoTripulada(codigo, nombre.getText().trim(), destino.getText().trim(), p, d, agencia.getValue(), dispositivo.getValue());
    }
    @FXML private void agregar() {
        if (!listo) return;
        try { gestor.agregar(leer(Integer.parseInt(id.getText().trim()))); actualizar(); }
        catch (IOException | MisionExistenteException | IllegalArgumentException e) { error(e.getMessage()); }
    }
    @FXML private void modificar() {
        if (!listo) return;
        MisionEspecial m = lista.getSelectionModel().getSelectedItem();
        if (m == null) { error("Seleccioná una misión"); return; }
        try { gestor.modificar(m, leer(m.getIdMision())); actualizar(); }
        catch (IOException | IllegalArgumentException e) { error(e.getMessage()); }
    }
    @FXML private void eliminar() {
        if (!listo) return;
        MisionEspecial m = lista.getSelectionModel().getSelectedItem();
        if (m == null) { error("Seleccioná una misión"); return; }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION, "¿Desea eliminar la siguiente misión?\n\n" + m.toString());
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try { gestor.eliminar(m); actualizar(); } catch (IOException e) { error(e.getMessage()); }
        }
    }
    @FXML private void seleccionar() {
        MisionEspecial m = lista.getSelectionModel().getSelectedItem();
        if (m == null) return;
        id.setText(String.valueOf(m.getIdMision())); id.setDisable(true);
        nombre.setText(m.getNombre()); destino.setText(m.getDestino());
        presupuesto.setText(String.valueOf(m.getPresupuesto())); duracion.setText(String.valueOf(m.getDuracionEstimada()));
        agencia.setValue(null);
        for (Agencia a : agencia.getItems()) if (a.getId() == m.getAgencia().getId()) agencia.setValue(a);
        if (m instanceof MisionTripulada) {
            tripulada.setSelected(true); astronautas.setText(String.valueOf(((MisionTripulada)m).getCantidadAstronautas()));
        } else { noTripulada.setSelected(true); dispositivo.setValue(((MisionNoTripulada)m).getTipoDispositivo()); }
        cambiarTipo();
    }
    @FXML private void limpiar() {
        lista.getSelectionModel().clearSelection(); id.setDisable(false);
        id.clear(); nombre.clear(); destino.clear(); presupuesto.clear(); duracion.clear(); astronautas.clear();
        agencia.setValue(null); dispositivo.setValue(null); tripulada.setSelected(true); cambiarTipo();
    }
    private void actualizar() { lista.getItems().setAll(gestor.listar()); limpiar(); }
    @FXML private void exportar() {
        if (!listo) return;
        try { int cantidad = gestor.exportarAltoPresupuesto(); mostrar("Exportación", "Se exportaron " + cantidad + " misiones a misiones_alto_presupuesto.txt"); }
        catch (IOException e) { error(e.getMessage()); }
    }
    @FXML private void verAltoPresupuesto() {
        if (!listo) return;
        try { String texto = gestor.leerAltoPresupuesto(); mostrar("Misiones de alto presupuesto", texto.isEmpty() ? "No hay misiones superiores a 100 millones" : texto); }
        catch (IOException e) { error(e.getMessage()); }
    }
    @FXML private void verTotal() { if (listo) mostrar("Presupuesto total", gestor.presupuestoTotal() + " millones USD\nMisiones registradas: " + gestor.listar().size()); }
    private void mostrar(String titulo, String texto) {
        Alert a = new Alert(Alert.AlertType.INFORMATION); a.setTitle(titulo); a.setHeaderText(titulo);
        TextArea area = new TextArea(texto); area.setEditable(false); area.setWrapText(true); a.getDialogPane().setContent(area); a.showAndWait();
    }
    private void error(String mensaje) { new Alert(Alert.AlertType.ERROR, mensaje).showAndWait(); }
}
