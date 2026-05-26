import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ConexionAPI {

    private static final String API_URL =
        "https://api.open-meteo.com/v1/forecast?latitude=4.71&longitude=-74.07&current=temperature_2m,relative_humidity_2m,wind_speed_10m&timezone=America%2FBogota";

    public boolean verificarConexion() {
        try {
            URL url = new URL(API_URL);
            HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
            conexion.setRequestMethod("GET");
            conexion.setConnectTimeout(5000);
            conexion.setReadTimeout(5000);
            int codigo = conexion.getResponseCode();
            conexion.disconnect();
            return (codigo == 200);
        } catch (Exception e) {
            return false;
        }
    }

    public String obtenerDatosAmbientales() {
        try {
            URL url = new URL(API_URL);
            HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
            conexion.setRequestMethod("GET");
            conexion.setConnectTimeout(5000);
            conexion.setReadTimeout(5000);

            int codigo = conexion.getResponseCode();
            if (codigo != 200) {
                return null;
            }

            BufferedReader lector = new BufferedReader(
                new InputStreamReader(conexion.getInputStream())
            );
            StringBuilder respuesta = new StringBuilder();
            String linea;
            while ((linea = lector.readLine()) != null) {
                respuesta.append(linea);
            }
            lector.close();
            conexion.disconnect();

            return respuesta.toString();

        } catch (Exception e) {
            return null;
        }
    }

    public String generarConsejoAmbiental() {
        String datos = obtenerDatosAmbientales();

        if (datos == null) {
            return "Sin conexion a internet. No se pudo obtener datos ambientales.";
        }

        try {
            double temperatura = extraerValor(datos, "temperature_2m\":");
            double humedad = extraerValor(datos, "relative_humidity_2m\":");
            double viento = extraerValor(datos, "wind_speed_10m\":");

            StringBuilder consejo = new StringBuilder();
            consejo.append("=== CONDICIONES AMBIENTALES HOY ===\n\n");
            consejo.append("Temperatura: ").append(temperatura).append(" C\n");
            consejo.append("Humedad: ").append(humedad).append("%\n");
            consejo.append("Viento: ").append(viento).append(" km/h\n\n");
            consejo.append("=== CONSEJO PARA DORMIR MEJOR ===\n\n");

            if (temperatura > 25) {
                consejo.append("Hace calor hoy. Usa ropa ligera para dormir y ventila tu cuarto.\n");
                consejo.append("La temperatura ideal para dormir es entre 18-20 grados.\n");
            } else if (temperatura < 15) {
                consejo.append("Hace frio hoy. Asegurate de abrigarte bien para dormir.\n");
                consejo.append("El frio moderado puede mejorar la calidad del sueno.\n");
            } else {
                consejo.append("La temperatura es ideal para dormir bien esta noche.\n");
                consejo.append("Aprovecha para establecer una hora fija de descanso.\n");
            }

            if (humedad > 70) {
                consejo.append("Alta humedad detectada. Puede dificultar el sueno.\n");
                consejo.append("Considera ventilar tu habitacion antes de dormir.\n");
            }

            consejo.append("\nFuente: Open-Meteo API (datos en tiempo real)");
            return consejo.toString();

        } catch (Exception e) {
            return "Se conecto a internet pero hubo un error procesando los datos.\nRespuesta recibida: " + datos.substring(0, Math.min(datos.length(), 100));
        }
    }

    private double extraerValor(String json, String clave) {
        // Primero buscamos dentro del bloque "current":{...} para evitar
        // encontrar la misma clave en "current_units" que tiene texto, no números
        int bloqueInicio = json.indexOf("\"current\":{");
        String zona = (bloqueInicio != -1) ? json.substring(bloqueInicio) : json;

        int inicio = zona.indexOf(clave);
        if (inicio == -1) return 0.0;
        inicio += clave.length();

        // Saltar espacios si los hay
        while (inicio < zona.length() && zona.charAt(inicio) == ' ') inicio++;

        int fin = inicio;
        while (fin < zona.length() && (Character.isDigit(zona.charAt(fin))
                || zona.charAt(fin) == '.'
                || zona.charAt(fin) == '-')) {
            fin++;
        }

        if (inicio == fin) return 0.0;
        return Double.parseDouble(zona.substring(inicio, fin));
    }

    public String getEstadoConexion() {
        if (verificarConexion()) {
            return "Conectado a internet - Open-Meteo API activa";
        } else {
            return "Sin conexion a internet";
        }
    }
}
