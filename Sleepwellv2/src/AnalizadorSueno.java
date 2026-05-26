public class AnalizadorSueno {

    public String analizarSueno(Usuario usuario) {
        StringBuilder resultado = new StringBuilder();
        double horas = usuario.getHorasSueno();
        String horaDormir = usuario.getHoraDormir();

        resultado.append("=== ANÁLISIS DE SUEÑO ===\n\n");
        resultado.append("Horas de sueño: ").append(horas).append("h\n");
        resultado.append("Hora de dormir: ").append(horaDormir).append("\n");
        resultado.append("Hora de despertar: ").append(usuario.getHoraDespertar()).append("\n\n");

        if (horas < 6) {
            resultado.append("ALERTA: Duermes MUY POCO. Los expertos recomiendan mínimo 7-8h.\n");
        } else if (horas < 7) {
            resultado.append("ADVERTENCIA: Duermes un poco menos de lo recomendado.\n");
        } else if (horas <= 9) {
            resultado.append("Tus horas de sueño están en el rango recomendado.\n");
        } else {
            resultado.append("Duermes más de 9 horas. Podría indicar fatiga o falta de motivación.\n");
        }

        if (esDespuesDeMedianoche(horaDormir)) {
            resultado.append("Te acuestas muy tarde. Esto afecta la calidad del sueño.\n");
        }

        return resultado.toString();
    }

    private boolean esDespuesDeMedianoche(String hora) {
        try {
            int horaNum = Integer.parseInt(hora.split(":")[0]);
            return (horaNum >= 0 && horaNum < 5) || horaNum >= 23;
        } catch (Exception e) {
            return false;
        }
    }

    public int calcularPuntuacionBienestar(Usuario usuario) {
        int puntuacion = 10;

        if (usuario.getHorasSueno() < 6) puntuacion -= 3;
        else if (usuario.getHorasSueno() < 7) puntuacion -= 1;

        if (usuario.getNivelEstres() >= 8) puntuacion -= 3;
        else if (usuario.getNivelEstres() >= 6) puntuacion -= 1;

        if (esDespuesDeMedianoche(usuario.getHoraDormir())) puntuacion -= 2;

        if (puntuacion < 1) puntuacion = 1;

        return puntuacion;
    }
}
