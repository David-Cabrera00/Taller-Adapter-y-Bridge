public class ServicioWhatsAppExterno {
    public String sendMessage(String celular, String texto) {
        return "WhatsApp enviado al número " + celular +
                "\nMensaje: " + texto;
    }
}

