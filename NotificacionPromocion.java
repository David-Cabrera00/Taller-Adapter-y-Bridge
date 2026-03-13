public class NotificacionPromocion extends Notificacion {
    public NotificacionPromocion(CanalEnvio canal) {
        super(canal);
    }

    @Override
    protected String construirMensaje(String cliente, String detalle) {
        return "Hola " + cliente + ", tenemos una promoción especial para ti: " + detalle +
                ". Aprovecha esta oportunidad en el gimnasio.";
    }

    @Override
    public String getTipo() {
        return "Promoción";
    }
}
