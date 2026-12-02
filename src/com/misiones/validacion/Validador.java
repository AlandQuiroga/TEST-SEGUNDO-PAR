package com.misiones.validacion;

import com.misiones.excepciones.ValidacionException;

public interface Validador<T> {

    void validar(T elemento) throws ValidacionException;
}
