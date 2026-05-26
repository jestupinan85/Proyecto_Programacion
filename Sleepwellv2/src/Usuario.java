import java.io.Serializable;
import java.util.ArrayList;

public class Usuario implements Serializable {

    private String nombre;
    private String carrera;
    private double horasSueno;
    private String horaDormir;
    private String horaDespertar;
    private int nivelEstres;
    private ArrayList<Actividad> actividades;

    public Usuario(String nombre, String carrera, double horasSueno,
                   String horaDormir, String horaDespertar, int nivelEstres) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.horasSueno = horasSueno;
        this.horaDormir = horaDormir;
        this.horaDespertar = horaDespertar;
        this.nivelEstres = nivelEstres;
        this.actividades = new ArrayList<>();
    }

    public void agregarActividad(Actividad actividad) {
        actividades.add(actividad);
    }

    public String getNombre() { return nombre; }
    public String getCarrera() { return carrera; }
    public double getHorasSueno() { return horasSueno; }
    public String getHoraDormir() { return horaDormir; }
    public String getHoraDespertar() { return horaDespertar; }
    public int getNivelEstres() { return nivelEstres; }
    public ArrayList<Actividad> getActividades() { return actividades; }

    @Override
    public String toString() {
        return "Estudiante: " + nombre + " | Carrera: " + carrera +
               " | Horas de sueño: " + horasSueno + "h | Estrés: " + nivelEstres + "/10";
    }
}
