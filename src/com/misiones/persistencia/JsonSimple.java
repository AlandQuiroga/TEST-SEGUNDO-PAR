package com.misiones.persistencia;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

final class JsonSimple {

    private final String texto;
    private int pos;

    private JsonSimple(String texto) {
        this.texto = texto;
    }

    static Object parsear(String texto) {
        JsonSimple parser = new JsonSimple(texto);
        Object valor = parser.leerValor();
        parser.saltarEspacios();
        if (parser.pos != texto.length()) {
            throw new IllegalArgumentException("Contenido inesperado en la posición " + parser.pos);
        }
        return valor;
    }

    private Object leerValor() {
        saltarEspacios();
        if (pos >= texto.length()) {
            throw new IllegalArgumentException("Fin inesperado del JSON");
        }
        char c = texto.charAt(pos);
        switch (c) {
            case '{':
                return leerObjeto();
            case '[':
                return leerArreglo();
            case '"':
                return leerCadena();
            case 't':
                consumirLiteral("true");
                return Boolean.TRUE;
            case 'f':
                consumirLiteral("false");
                return Boolean.FALSE;
            case 'n':
                consumirLiteral("null");
                return null;
            default:
                return leerNumero();
        }
    }

    private Map<String, Object> leerObjeto() {
        Map<String, Object> mapa = new LinkedHashMap<>();
        pos++;
        saltarEspacios();
        if (texto.charAt(pos) == '}') {
            pos++;
            return mapa;
        }
        while (true) {
            saltarEspacios();
            String clave = leerCadena();
            saltarEspacios();
            esperar(':');
            mapa.put(clave, leerValor());
            saltarEspacios();
            char c = texto.charAt(pos++);
            if (c == '}') {
                return mapa;
            }
            if (c != ',') {
                throw new IllegalArgumentException("Se esperaba ',' o '}' en la posición " + (pos - 1));
            }
        }
    }

    private List<Object> leerArreglo() {
        List<Object> lista = new ArrayList<>();
        pos++;
        saltarEspacios();
        if (texto.charAt(pos) == ']') {
            pos++;
            return lista;
        }
        while (true) {
            lista.add(leerValor());
            saltarEspacios();
            char c = texto.charAt(pos++);
            if (c == ']') {
                return lista;
            }
            if (c != ',') {
                throw new IllegalArgumentException("Se esperaba ',' o ']' en la posición " + (pos - 1));
            }
        }
    }

    private String leerCadena() {
        esperar('"');
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (pos >= texto.length()) {
                throw new IllegalArgumentException("Cadena sin cerrar");
            }
            char c = texto.charAt(pos++);
            if (c == '"') {
                return sb.toString();
            }
            if (c == '\\') {
                char e = texto.charAt(pos++);
                switch (e) {
                    case 'n':
                        sb.append('\n');
                        break;
                    case 't':
                        sb.append('\t');
                        break;
                    case 'r':
                        sb.append('\r');
                        break;
                    case 'b':
                        sb.append('\b');
                        break;
                    case 'f':
                        sb.append('\f');
                        break;
                    case 'u':
                        sb.append((char) Integer.parseInt(texto.substring(pos, pos + 4), 16));
                        pos += 4;
                        break;
                    default:
                        sb.append(e);
                }
            } else {
                sb.append(c);
            }
        }
    }

    private Double leerNumero() {
        int inicio = pos;
        while (pos < texto.length() && "+-0123456789.eE".indexOf(texto.charAt(pos)) >= 0) {
            pos++;
        }
        if (inicio == pos) {
            throw new IllegalArgumentException("Valor inesperado en la posición " + pos);
        }
        return Double.parseDouble(texto.substring(inicio, pos));
    }

    private void consumirLiteral(String literal) {
        if (!texto.startsWith(literal, pos)) {
            throw new IllegalArgumentException("Valor inesperado en la posición " + pos);
        }
        pos += literal.length();
    }

    private void esperar(char esperado) {
        if (pos >= texto.length() || texto.charAt(pos) != esperado) {
            throw new IllegalArgumentException("Se esperaba '" + esperado + "' en la posición " + pos);
        }
        pos++;
    }

    private void saltarEspacios() {
        while (pos < texto.length() && Character.isWhitespace(texto.charAt(pos))) {
            pos++;
        }
    }
}
