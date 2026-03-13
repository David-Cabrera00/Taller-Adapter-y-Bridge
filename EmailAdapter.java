public class EmailAdapter implements CanalEnvio {
    private final ServicioCorreoExterno servicioCorreo;

    public EmailAdapter() {
        servicioCorreo = new ServicioCorreoExterno();
    }

    @Override
    public String enviar(String destino, String contenido) {
        String correo = destino == null ? "" : destino.trim();

        if (!correo.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            return "Error: el correo no tiene un formato válido.";
        }

        return servicioCorreo.sendMail(correo, "Notificación del gimnasio", contenido);
    }

    @Override
    public String getNombreCanal() {
        return "Email";
    }
}
