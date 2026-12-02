package com.misiones.servicio;

import com.misiones.excepciones.MisionDuplicadaException;
import com.misiones.excepciones.MisionNoEncontradaException;
import com.misiones.excepciones.PersistenciaException;
import com.misiones.excepciones.ValidacionException;
import com.misiones.modelo.Mision;
import com.misiones.persistencia.Persistidor;
import com.misiones.repositorio.Repositorio;
import com.misiones.validacion.Validador;

import java.util.List;
import java.util.stream.Collectors;

public class MisionServicio {

    public static final double UMBRAL_ALTO_PRESUPUESTO = 100_000_000d;

    private final Repositorio<Mision, Integer> repositorio;
    private final Persistidor<Mision> persistidor;
    private final Validador<Mision> validador;

    public MisionServicio(Repositorio<Mision, Integer> repositorio, Persistidor<Mision> persistidor,
                          Validador<Mision> validador) {
        this.repositorio = repositorio;
        this.persistidor = persistidor;
        this.validador = validador;
    }

    public void agregar(Mision mision) throws ValidacionException, MisionDuplicadaException {
        validador.validar(mision);
        if (repositorio.existe(mision.getIdMision())) {
            throw new MisionDuplicadaException("Ya existe una misión con el id " + mision.getIdMision());
        }
        repositorio.agregar(mision);
    }

    public void modificar(Mision mision) throws ValidacionException, MisionNoEncontradaException {
        validador.validar(mision);
        if (!repositorio.existe(mision.getIdMision())) {
            throw new MisionNoEncontradaException("No existe una misión con el id " + mision.getIdMision());
        }
        repositorio.modificar(mision);
    }

    public Mision eliminar(int idMision) throws MisionNoEncontradaException {
        Mision eliminada = repositorio.eliminar(idMision);
        if (eliminada == null) {
            throw new MisionNoEncontradaException("No existe una misión con el id " + idMision);
        }
        return eliminada;
    }

    public List<Mision> listar() {
        return repositorio.listar();
    }

    public List<Mision> listarAltoPresupuesto() {
        return repositorio.listar().stream()
                .filter(m -> m.getPresupuesto() > UMBRAL_ALTO_PRESUPUESTO)
                .collect(Collectors.toList());
    }

    public double presupuestoTotal() {
        return repositorio.listar().stream().mapToDouble(Mision::getPresupuesto).sum();
    }

    public void guardar() throws PersistenciaException {
        persistidor.guardar(repositorio.listar());
    }

    public void cargar() throws PersistenciaException {
        repositorio.reemplazarTodo(persistidor.cargar());
    }
}
