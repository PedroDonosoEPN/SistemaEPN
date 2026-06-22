package epn.sistema;

import java.util.List;

public class SAEW extends SistemaEPN implements IAccion {
    
    // Tu constructor original
    public SAEW() {
    }

    // --- MÉTODOS DE LA INTERFAZ (Tu código original) ---
    @Override
    public boolean on() {
        System.out.println("SAEW encendido");
        return true;
    }

    @Override
    public boolean off() {
        System.out.println("SAEW apagado");
        return true;
    }

    // --- MÉTODOS NUEVOS SEGÚN UML ---
    
    // Métodos públicos (+)
    public boolean tramitarCertificado(String correo) {
        System.out.println("Tramitando certificado en SAEW para: " + correo);
        return true;
    }

    public List<String> gestionarMaterias(List<String> listaMaterias) {
        System.out.println("Procesando la gestión de " + listaMaterias.size() + " materias en el sistema.");
        return listaMaterias;
    }

    public String gestionarMatricula() {
        System.out.println("Iniciando proceso de gestión de matrícula.");
        return "Estado de matrícula actualizado";
    }

    public String gestionarCitaAcademica() {
        System.out.println("Generando horario de cita académica.");
        return "Cita asignada";
    }

    public boolean pagarMatricula(float monto) {
        System.out.println("Procesando pago de matrícula por un monto de: $" + monto);
        return true;
    }

    // Métodos privados (-)
    private boolean descargarMatricula() {
        System.out.println("Descargando documento de matrícula en formato PDF...");
        return true;
    }

    private String visualizarPago() {
        System.out.println("Consultando el registro de pagos del estudiante.");
        return "Detalle del pago";
    }
}