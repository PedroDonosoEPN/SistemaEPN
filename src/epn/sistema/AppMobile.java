package epn.sistema;

public class AppMobile extends SistemaEPN implements IAccion {
    
    // --- ATRIBUTOS NUEVOS SEGÚN UML ---
    private Boolean estadoConexion;
    private String usuarioLogueado;

    // Tu constructor original
    public AppMobile() {
    }

    // --- MÉTODOS DE LA INTERFAZ (Tu código original) ---
    @Override
    public boolean on() {
        System.out.println("AppMobile encendida");
        return true;
    }

    @Override
    public boolean off() {
        System.out.println("AppMobile apagada");
        return true;
    }

    // --- MÉTODOS NUEVOS SEGÚN UML ---
    public boolean iniciarSesion(String usuario, String pass) {
        System.out.println("Conectando con los servidores de la Poli...");
        System.out.println("Autenticando credenciales para: " + usuario);
        
        // Simulación de un logueo exitoso
        this.usuarioLogueado = usuario;
        this.estadoConexion = true;
        return true;
    }

    public String mostrarMenuPrincipal() {
        if (estadoConexion != null && estadoConexion) {
            return "=== MENÚ APP MOBILE EPN ===\n" +
                   "Bienvenido, " + usuarioLogueado + "\n" +
                   "1. Acceder al SAEW\n" +
                   "2. Acceder a Atenea\n" +
                   "3. Cerrar Sesión";
        }
        return "Error: Debes iniciar sesión primero.";
    }
}