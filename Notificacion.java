public abstract class Notificacion {
    protected CanalEnvio canal;

    public Notificacion(CanalEnvio canal) {
        this.canal = canal;
    }

    public String procesarEnvio(String cliente, String destino, String detalle) {
        String nombre = cliente == null ? "" : cliente.trim();
        String contacto = destino == null ? "" : destino.trim();
        String texto = detalle == null ? "" : detalle.trim();

        if (nombre.isEmpty() || contacto.isEmpty() || texto.isEmpty()) {
            return "Error: todos los campos son obligatorios.";
        }

        String mensajeFinal = construirMensaje(nombre, texto);
        return canal.enviar(contacto, mensajeFinal);
    }

    protected abstract String construirMensaje(String cliente, String detalle);

    public abstract String getTipo();
}

