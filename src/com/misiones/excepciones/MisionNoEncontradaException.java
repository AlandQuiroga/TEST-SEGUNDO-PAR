package com.misiones.excepciones;

public class MisionNoEncontradaException extends MisionException {

    private static final long serialVersionUID = 1L;

    public MisionNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}
