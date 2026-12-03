package entidades;

import java.io.Serializable;

public abstract class MisionEspecial implements Serializable {
    private static final long serialVersionUID = 1L;

    private int idMision;
    private String nombre;
    private String destino;
    private double presupuesto;
    private int duracionEstimada;
    private Agencia agencia;

    public MisionEspecial() {}

    public MisionEspecial(int idMision, String nombre, String destino, double presupuesto, int duracionEstimada, Agencia agencia) {
        this.idMision = idMision;
        this.nombre = nombre;
        this.destino = destino;
        this.presupuesto = presupuesto;
        this.duracionEstimada = duracionEstimada;
        this.agencia = agencia;
    }

    public int getIdMision() { return idMision; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }
    public double getPresupuesto() { return presupuesto; }
    public void setPresupuesto(double presupuesto) { this.presupuesto = presupuesto; }
    public int getDuracionEstimada() { return duracionEstimada; }
    public void setDuracionEstimada(int duracionEstimada) { this.duracionEstimada = duracionEstimada; }
    public Agencia getAgencia() { return agencia; }
    public void setAgencia(Agencia agencia) { this.agencia = agencia; }

    @Override
    public String toString() {
        return "ID: " + idMision + " | " + nombre + " ➔ Destino: " + destino + " | Presupuesto: $" + presupuesto + "M USD | Días: " + duracionEstimada + " | Agencia: " + agencia.getNombre();
    }
}
