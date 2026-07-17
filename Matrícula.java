void main() {
    println("""
        ===========================================
        |   SISTEMA DE MATRÍCULA - PUCE TEC       |
        |      Carrera de Desarrollo de Software  |
        ===========================================
        """);

    String nombreUsuario = "";
    String materiaPrerrequisito = "Fundamentos de Programación";
    double notaPrerrequisito = 0.0;

    nombreUsuario = readln("Ingrese el nombre del estudiante: ");
    String tipoEstudiante = readln("¿Es estudiante de reingreso o arrastre? (S/N): ");

    // AQUÍ ESTÁ EL ERROR: El arreglo inicia en null
    String[] hMaterias = null;

    if (tipoEstudiante.equalsIgnoreCase("S")) {
        hMaterias = new String[]{ materiaPrerrequisito };
        String inputNota = readln("Ingrese la nota final obtenida en '" + materiaPrerrequisito + "' (0-10): ");
        notaPrerrequisito = Double.parseDouble(inputNota);
    } else {
        println("-> Registrando como estudiante de Primer Semestre...");
    }

    println("\n--- MATERIA A SOLICITAR ---");
    println("Materia destino: [ Estructuras de Datos ] (Requisito: Haber aprobado Fundamentos con >= 7.0)");
    String reqCupo = readln("¿Desea solicitar el cupo para esta materia? (S/N): ");

    if (reqCupo.equalsIgnoreCase("S")) {
        boolean tienePrerrequisito = false;

        // ERROR CRÍTICO ORIGINAL: Si es estudiante nuevo, hMaterias es null
        // y hMaterias.length va a romper el programa con un NullPointerException
        for (int i = 0; i < hMaterias.length; i++) {
            if (hMaterias[i].equals(materiaPrerrequisito)) {
                tienePrerrequisito = true;
            }
        }

        String resultadoMatricula = switch (String.valueOf(tienePrerrequisito)) {
            case "true" -> {
                if (notaPrerrequisito >= 7.0) {
                    yield "MATRÍCULA APROBADA: Cumple con el prerrequisito.";
                } else {
                    yield "MATRÍCULA RECHAZADA: Reprobó el prerrequisito con " + notaPrerrequisito;
                }
            }
            case "false" -> "MATRÍCULA RECHAZADA: No cuenta con el prerrequisito en su historial.";
            default -> "Error del sistema.";
        };

        println("\n[RESULTADO]: " + resultadoMatricula);

    } else {
        println("\nProceso finalizado. No se solicitaron materias de segundo nivel.");
    }
}