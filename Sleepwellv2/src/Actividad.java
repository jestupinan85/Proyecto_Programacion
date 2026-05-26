import java.io.Serializable;

public class Actividad implements Serializable {

    public static final String[] TIPOS = {
        "Estudio", "Clase", "Descanso", "Ejercicio", "Trabajo", "Ocio", "Sueño"
    };

    public static final String[] DIAS = {
        "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
    };

    private String dia;
    private String hora;
    private String tipo;
    private String descripcion;

    public Actividad(String dia, String hora, String tipo, String descripcion) {
        this.dia = dia;
        this.hora = hora;
        this.tipo = tipo;
        this.descripcion = descripcion;
    }

    public String getDia() { return dia; }
    public String getHora() { return hora; }
    public String getTipo() { return tipo; }
    public String getDescripcion() { return descripcion; }

    public int getHoraEnMinutos() {
        try {
            String[] partes = hora.split(":");
            int horas = Integer.parseInt(partes[0]);
            int minutos = (partes.length > 1) ? Integer.parseInt(partes[1]) : 0;
            return horas * 60 + minutos;
        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public String toString() {
        return hora + " - " + tipo + (descripcion.isEmpty() ? "" : " (" + descripcion + ")");
    }
}
