package com.misiones.excepciones;

public class MisionDuplicadaException extends MisionException {

    private static final long serialVersionUID = 1L;

    public MisionDuplicadaException(String mensaje) {
        super(mensaje);
    }
}
