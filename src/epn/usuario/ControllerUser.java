package epn.usuario;
import java.util.ArrayList;
import java.util.List;

public class ControllerUser {
    
    // Lista para almacenar los usuarios registrados en el sistema
    private List<Persona> listaUsuarios;

    public ControllerUser() {
        this.listaUsuarios = new ArrayList<>();
    }

    /**
     * Registra un nuevo estudiante en el sistema.
     */
    public boolean registrarEstudiante(Estudiante estudiante) {
        // Verifica que el objeto no sea nulo antes de agregarlo
        if (estudiante != null) {
            return listaUsuarios.add(estudiante);
        }
        return false; // Retorna falso si el estudiante es nulo
    }

}