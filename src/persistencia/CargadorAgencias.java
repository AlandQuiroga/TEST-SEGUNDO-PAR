package persistencia;
import entidades.Agencia;
import java.io.*;
import java.util.*;

public class CargadorAgencias {
    public static List<Agencia> cargar() throws IOException {
        List<Agencia> agencias = new ArrayList<>();
        String[] claves = {"id", "nombre", "pais", "anioFundacion", "email"};
        String[] datos = new String[5];
        try (BufferedReader br = new BufferedReader(new FileReader("agencias.json"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.startsWith("\"")) {
                    String[] par = linea.split(":", 2);
                    if (par.length != 2) throw new IOException("Línea JSON incorrecta: " + linea);
                    String clave = par[0].replace("\"", "").trim();
                    String valor = par[1].trim();
                    if (valor.endsWith(",")) valor = valor.substring(0, valor.length() - 1);
                    valor = valor.replace("\"", "").trim();
                    for (int i = 0; i < claves.length; i++) if (claves[i].equals(clave)) datos[i] = valor;
                } else if (linea.startsWith("}")) {
                    for (String d : datos) if (d == null) throw new IOException("Agencia incompleta en el JSON");
                    agencias.add(new Agencia(Integer.parseInt(datos[0]), datos[1], datos[2], Integer.parseInt(datos[3]), datos[4]));
                    datos = new String[5];
                }
            }
        }
        return agencias;
    }
}
