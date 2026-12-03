package entidades;

public class MisionTripulada extends MisionEspecial {
    private int cantidadAstronautas;

    public MisionTripulada() {}

    public MisionTripulada(int idMision, String nombre, String destino, double presupuesto, int duracionEstimada, Agencia agencia, int cantidadAstronautas) {
        super(idMision, nombre, destino, presupuesto, duracionEstimada, agencia);
        this.cantidadAstronautas = cantidadAstronautas;
    }

    public int getCantidadAstronautas() { return cantidadAstronautas; }
    public void setCantidadAstronautas(int cantidadAstronautas) { this.cantidadAstronautas = cantidadAstronautas; }

    @Override
    public String toString() {
        return super.toString() + " | [Tripulada] Astronautas: " + cantidadAstronautas;
    }
}
