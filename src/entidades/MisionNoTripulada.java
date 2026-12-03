package entidades;

public class MisionNoTripulada extends MisionEspecial {
    private TipoDispositivo tipoDispositivo;

    public MisionNoTripulada() {}

    public MisionNoTripulada(int idMision, String nombre, String destino, double presupuesto, int duracionEstimada, Agencia agencia, TipoDispositivo tipoDispositivo) {
        super(idMision, nombre, destino, presupuesto, duracionEstimada, agencia);
        this.tipoDispositivo = tipoDispositivo;
    }

    public TipoDispositivo getTipoDispositivo() { return tipoDispositivo; }
    public void setTipoDispositivo(TipoDispositivo tipoDispositivo) { this.tipoDispositivo = tipoDispositivo; }

    @Override
    public String toString() {
        return super.toString() + " | [No Tripulada] Dispositivo: " + tipoDispositivo;
    }
}
