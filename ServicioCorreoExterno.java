public class ServicioCorreoExterno {
    public String sendMail(String correo, String titulo, String body) {
        return "Correo enviado a " + correo +
                "\nAsunto: " + titulo +
                "\nContenido: " + body;
    }
}
