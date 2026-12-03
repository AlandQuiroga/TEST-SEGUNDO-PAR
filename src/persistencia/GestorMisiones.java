package persistencia;
import entidades.MisionEspecial;
import excepciones.MisionExistenteException;
import java.io.*;
import java.util.*;

public class GestorMisiones {
    private List<MisionEspecial> misiones = new ArrayList<>();
    public List<MisionEspecial> listar() { return new ArrayList<>(misiones); }
    public void agregar(MisionEspecial m) throws MisionExistenteException, IOException {
        for (MisionEspecial actual : misiones) {
            if (actual.getIdMision() == m.getIdMision()) throw new MisionExistenteException("Ya existe una misión con el id " + m.getIdMision());
        }
        List<MisionEspecial> copia = listar();
        copia.add(m);
        guardar(copia);
    }
    public void modificar(MisionEspecial anterior, MisionEspecial nueva) throws IOException {
        if (anterior.getIdMision() != nueva.getIdMision()) throw new IllegalArgumentException("No se puede cambiar el ID");
        List<MisionEspecial> copia = listar();
        copia.set(copia.indexOf(anterior), nueva);
        guardar(copia);
    }
    public void eliminar(MisionEspecial m) throws IOException {
        List<MisionEspecial> copia = listar();
        copia.remove(m);
        guardar(copia);
    }
    private void guardar(List<MisionEspecial> copia) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("misiones.bin"))) {
            out.writeObject(copia);
        }
        misiones = copia;
    }
    @SuppressWarnings("unchecked")
    public void cargar() throws IOException, ClassNotFoundException {
        if (!new File("misiones.bin").exists()) return;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("misiones.bin"))) {
            misiones = (List<MisionEspecial>) in.readObject();
        }
    }
    public double presupuestoTotal() {
        double total = 0;
        for (MisionEspecial m : misiones) total += m.getPresupuesto();
        return total;
    }
    public int exportarAltoPresupuesto() throws IOException {
        int cantidad = 0;
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("misiones_alto_presupuesto.txt"))) {
            for (MisionEspecial m : misiones) {
                if (m.getPresupuesto() > 100) { bw.write(m.toString()); bw.newLine(); cantidad++; }
            }
        }
        return cantidad;
    }
    public String leerAltoPresupuesto() throws IOException {
        if (!new File("misiones_alto_presupuesto.txt").exists()) throw new IOException("Todavía no se exportaron misiones de alto presupuesto");
        String contenido = "";
        try (BufferedReader br = new BufferedReader(new FileReader("misiones_alto_presupuesto.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) contenido += linea + "\n";
        }
        return contenido;
    }
}
