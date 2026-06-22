package epn.sistema;

public class Atenea extends SistemaEPN implements IAccion {
    
    // --- ATRIBUTOS (Ajustados al UML) ---
    private String tipoCertificado;
    private Float costoTramite;
    private String estadoSolicitud;

    // Tu constructor original
    public Atenea() {
    }

    // --- MÉTODOS DE LA INTERFAZ (Tu código original) ---
    @Override
    public boolean on() {
        System.out.println("Atenea encendida");
        return true;
    }
    
    @Override
    public boolean off() {
        System.out.println("Atenea apagada");
        return true;    
    }

    // --- MÉTODOS NUEVOS SEGÚN UML ---
    public boolean tramitarCertificado(String correo) {
        System.out.println("Iniciando trámite de certificado en Atenea para: " + correo);
        this.estadoSolicitud = "En proceso";
        return true;
    }

    public boolean verificarRequisitos(String codigoUnico) {
        System.out.println("Verificando requisitos académicos para el código: " + codigoUnico);
        return true;
    }

    public void enviarNotificacion(String correo) {
        System.out.println("Enviando notificación oficial al correo: " + correo);
    }
}