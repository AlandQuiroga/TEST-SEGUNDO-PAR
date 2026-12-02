package com.misiones.validacion;

import com.misiones.excepciones.ValidacionException;
import com.misiones.modelo.Mision;
import com.misiones.modelo.MisionNoTripulada;
import com.misiones.modelo.MisionTripulada;

public class MisionValidador implements Validador<Mision> {

    @Override
    public void validar(Mision mision) throws ValidacionException {
        if (mision == null) {
            throw new ValidacionException("La misión no puede ser nula");
        }
        if (mision.getIdMision() <= 0) {
            throw new ValidacionException("El id de la misión debe ser un entero positivo");
        }
        if (mision.getNombre() == null || mision.getNombre().trim().isEmpty()) {
            throw new ValidacionException("El nombre es obligatorio");
        }
        if (mision.getDestino() == null || mision.getDestino().trim().isEmpty()) {
            throw new ValidacionException("El destino es obligatorio");
        }
        if (mision.getPresupuesto() <= 0) {
            throw new ValidacionException("El presupuesto debe ser mayor a cero");
        }
        if (mision.getDuracionDias() <= 0) {
            throw new ValidacionException("La duración debe ser mayor a cero");
        }
        if (mision.getAgencia() == null) {
            throw new ValidacionException("Debe seleccionar una agencia espacial");
        }
        if (mision instanceof MisionTripulada && ((MisionTripulada) mision).getCantidadAstronautas() <= 0) {
            throw new ValidacionException("La cantidad de astronautas debe ser mayor a cero");
        }
        if (mision instanceof MisionNoTripulada && ((MisionNoTripulada) mision).getTipoDispositivo() == null) {
            throw new ValidacionException("Debe seleccionar un tipo de dispositivo");
        }
    }
}
