public class CanalSMS extends CanalMensajeria{
    public CanalSMS(String destinario, String mensaje) {
        super(destinario, mensaje);
    }
    @Override
    public void enviarMensaje() {
        System.out.println("-----------   CANAL SMS---------------");
        System.out.println("Destinatario =" + getDestinario());
        System.out.println("" + getTexto());
    }
}
