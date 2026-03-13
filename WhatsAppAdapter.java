public class WhatsAppAdapter implements CanalEnvio {
    private final ServicioWhatsAppExterno servicioWhatsApp;

    public WhatsAppAdapter() {
        servicioWhatsApp = new ServicioWhatsAppExterno();
    }

    @Override
    public String enviar(String destino, String contenido) {
        String numero = destino == null ? "" : destino.replaceAll("\\s+", "");

        if (!numero.matches("\\d{10}")) {
            return "Error: el número debe tener 10 dígitos.";
        }

        return servicioWhatsApp.sendMessage(numero, contenido);
    }

    @Override
    public String getNombreCanal() {
        return "WhatsApp";
    }
}

