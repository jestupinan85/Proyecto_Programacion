import java.util.ArrayList;
import java.util.HashMap;

public class GestorHorarios {

    public HashMap<String, ArrayList<Actividad>> organizarPorDia(ArrayList<Actividad> actividades) {
        HashMap<String, ArrayList<Actividad>> horario = new HashMap<>();

        for (String dia : Actividad.DIAS) {
            horario.put(dia, new ArrayList<>());
        }

        for (Actividad actividad : actividades) {
            String dia = actividad.getDia();
            if (horario.containsKey(dia)) {
                horario.get(dia).add(actividad);
            }
        }

        for (String dia : Actividad.DIAS) {
            ArrayList<Actividad> lista = horario.get(dia);
            for (int i = 0; i < lista.size() - 1; i++) {
                for (int j = 0; j < lista.size() - 1 - i; j++) {
                    if (lista.get(j).getHoraEnMinutos() > lista.get(j + 1).getHoraEnMinutos()) {
                        Actividad temp = lista.get(j);
                        lista.set(j, lista.get(j + 1));
                        lista.set(j + 1, temp);
                    }
                }
            }
        }

        return horario;
    }

    public String generarTablaHorario(Usuario usuario) {
        HashMap<String, ArrayList<Actividad>> horario = organizarPorDia(usuario.getActividades());
        StringBuilder sb = new StringBuilder();

        sb.append("==============================\n");
        sb.append("   HORARIO DE: ").append(usuario.getNombre()).append("\n");
        sb.append("==============================\n\n");

        for (String dia : Actividad.DIAS) {
            ArrayList<Actividad> lista = horario.get(dia);
            if (!lista.isEmpty()) {
                sb.append("=== ").append(dia.toUpperCase()).append(" ===\n");
                for (Actividad a : lista) {
                    sb.append("  ").append(a.toString()).append("\n");
                }
                sb.append("\n");
            }
        }

        if (usuario.getActividades().isEmpty()) {
            sb.append("  (No hay actividades registradas)\n");
        }

        return sb.toString();
    }

    public int contarTipo(ArrayList<Actividad> actividades, String tipo) {
        int contador = 0;
        for (Actividad a : actividades) {
            if (a.getTipo().equalsIgnoreCase(tipo)) {
                contador++;
            }
        }
        return contador;
    }
}
