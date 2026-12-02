package com.misiones.excepciones;

public class MisionException extends Exception {

    private static final long serialVersionUID = 1L;

    public MisionException(String mensaje) {
        super(mensaje);
    }

    public MisionException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
