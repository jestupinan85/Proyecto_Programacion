public class Recomendador implements Recomendacion {

    private GestorHorarios gestor;

    public Recomendador() {
        this.gestor = new GestorHorarios();
    }

    @Override
    public String generarRecomendaciones(Usuario usuario) {
        StringBuilder rec = new StringBuilder();
        rec.append("=== RECOMENDACIONES PERSONALIZADAS ===\n\n");

        int contador = 1;

        if (usuario.getHorasSueno() < 7) {
            rec.append(contador++).append(". Intenta dormir al menos 7-8 horas por noche.\n");
            rec.append("   Establece una rutina fija para acostarte.\n\n");
        }

        try {
            int hora = Integer.parseInt(usuario.getHoraDormir().split(":")[0]);
            if (hora >= 23 || hora < 5) {
                rec.append(contador++).append(". Intenta acostarte antes de las 11:00 PM.\n");
                rec.append("   El sueño antes de medianoche es más reparador.\n\n");
            }
        } catch (Exception e) { }

        if (usuario.getNivelEstres() >= 7) {
            rec.append(contador++).append(". Tu nivel de estrés es alto. Considera:\n");
            rec.append("   Técnicas de respiración o meditación (5 min al día).\n");
            rec.append("   Hablar con un tutor o psicólogo universitario.\n\n");
        }

        int descansos = gestor.contarTipo(usuario.getActividades(), "Descanso");
        if (descansos < 2) {
            rec.append(contador++).append(". Agrega más momentos de descanso en tu semana.\n");
            rec.append("   Toma pausas de 10-15 minutos entre sesiones de estudio.\n\n");
        }

        int ejercicios = gestor.contarTipo(usuario.getActividades(), "Ejercicio");
        if (ejercicios < 2) {
            rec.append(contador++).append(". Intenta hacer ejercicio al menos 3 veces por semana.\n");
            rec.append("   Aunque sean 30 minutos de caminata, ayuda mucho.\n\n");
        }

        int estudios = gestor.contarTipo(usuario.getActividades(), "Estudio");
        if (estudios < 3) {
            rec.append(contador++).append(". Organiza más tiempo de estudio en tu semana.\n");
            rec.append("   Usa técnica Pomodoro: 25 min estudio + 5 min descanso.\n\n");
        }

        if (contador == 1) {
            rec.append("Tus hábitos parecen estar bien equilibrados. Sigue así.\n");
        }

        return rec.toString();
    }

    @Override
    public String detectarRiesgos(Usuario usuario) {
        StringBuilder riesgos = new StringBuilder();
        riesgos.append("=== POSIBLES RIESGOS DETECTADOS ===\n\n");

        boolean hayRiesgos = false;

        if (usuario.getHorasSueno() < 6) {
            riesgos.append("PRIVACIÓN DE SUEÑO\n");
            riesgos.append("   Dormir menos de 6h afecta memoria, concentración y salud.\n\n");
            hayRiesgos = true;
        }

        if (usuario.getNivelEstres() >= 8) {
            riesgos.append("ESTRÉS ACADÉMICO SEVERO\n");
            riesgos.append("   Nivel de estrés muy alto. Riesgo de burnout.\n\n");
            hayRiesgos = true;
        } else if (usuario.getNivelEstres() >= 6) {
            riesgos.append("ESTRÉS ACADÉMICO MODERADO\n");
            riesgos.append("   Considera actividades de relajación.\n\n");
            hayRiesgos = true;
        }

        int trabajos = gestor.contarTipo(usuario.getActividades(), "Trabajo");
        if (trabajos >= 4 && usuario.getHorasSueno() < 7) {
            riesgos.append("FATIGA MENTAL\n");
            riesgos.append("   Trabajas mucho y duermes poco. Combinación peligrosa.\n\n");
            hayRiesgos = true;
        }

        int estudios = gestor.contarTipo(usuario.getActividades(), "Estudio");
        int clases = gestor.contarTipo(usuario.getActividades(), "Clase");
        if (clases > 0 && estudios == 0) {
            riesgos.append("RIESGO DE BAJO RENDIMIENTO ACADÉMICO\n");
            riesgos.append("   Tienes clases pero no registras tiempo de estudio.\n\n");
            hayRiesgos = true;
        }

        int ocio = gestor.contarTipo(usuario.getActividades(), "Ocio");
        if (ocio >= 5) {
            riesgos.append("EXCESO DE TIEMPO DE OCIO\n");
            riesgos.append("   Demasiado ocio puede afectar tu rendimiento académico.\n\n");
            hayRiesgos = true;
        }

        if (!hayRiesgos) {
            riesgos.append("No se detectaron riesgos graves. Bien hecho!\n");
        }

        return riesgos.toString();
    }
}
