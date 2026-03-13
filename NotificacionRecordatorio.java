public class NotificacionRecordatorio extends Notificacion {
    public NotificacionRecordatorio(CanalEnvio canal) {
        super(canal);
    }

    @Override
    protected String construirMensaje(String cliente, String detalle) {
        return "Hola " + cliente + ", te recordamos lo siguiente: " + detalle +
                ". Por favor comunícate con recepción si tienes dudas.";
    }

    @Override
    public String getTipo() {
        return "Recordatorio";
    }
}
