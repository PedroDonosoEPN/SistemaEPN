package epn.usuario;

import java.util.ArrayList;
import java.util.List;

public class Decano extends Persona {
    
    // Atributos privados
    private String facultad;
    private String nivelAcceso;

    // Constructor vacío
    public Decano() {
    }

    // Métodos operativos (+)
    public boolean autorizarMatricula(String alumno) {
        System.out.println("Decanato: Autorizando matrícula para el alumno " + alumno);
        return true;
    }

    public List<String> visualizarReporteAcademicoAlumno() {
        System.out.println("Decanato: Generando el reporte académico del alumno...");
        // Retornamos una lista vacía para que no dé error de compilación
        return new ArrayList<>(); 
    }
}