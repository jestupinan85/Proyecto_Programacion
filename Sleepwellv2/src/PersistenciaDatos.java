import java.io.*;

public class PersistenciaDatos {

    private static final String ARCHIVO = "sleepwell_datos.dat";

    public boolean guardarUsuario(Usuario usuario) {
        try {
            FileOutputStream archivo = new FileOutputStream(ARCHIVO);
            ObjectOutputStream salida = new ObjectOutputStream(archivo);
            salida.writeObject(usuario);
            salida.close();
            archivo.close();
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
            return false;
        }
    }

    public Usuario cargarUsuario() {
        try {
            FileInputStream archivo = new FileInputStream(ARCHIVO);
            ObjectInputStream entrada = new ObjectInputStream(archivo);
            Usuario usuario = (Usuario) entrada.readObject();
            entrada.close();
            archivo.close();
            return usuario;
        } catch (FileNotFoundException e) {
            return null;
        } catch (Exception e) {
            System.out.println("Error al cargar: " + e.getMessage());
            return null;
        }
    }

    public boolean existeArchivo() {
        File f = new File(ARCHIVO);
        return f.exists();
    }

    public boolean eliminarDatos() {
        File f = new File(ARCHIVO);
        return f.delete();
    }
}
