package epn.sistema;

public class SistemaEPN implements IAccion {
    
    // Atributos privados
    private String version;
    private String nombre;

    // Constructor vacío (útil para la herencia de las clases hijas)
    public SistemaEPN() {
    }

    // Constructor con parámetros
    public SistemaEPN(String version, String nombre) {
        this.version = version;
        this.nombre = nombre;
    }

    // --- MÉTODOS DE LA INTERFAZ ---
    @Override
    public boolean on() {
        System.out.println("Encendiendo el sistemaEPN...");
        return true;
    }

    @Override
    public boolean off() {
        System.out.println("Apagando el sistemaEPN...");
        return true;
    }
}