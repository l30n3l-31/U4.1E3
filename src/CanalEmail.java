public class CanalEmail extends CanalMensajeria {
    public CanalEmail(String destinario, String mensaje) {
        super(destinario, mensaje);
    }
    @Override
    public void enviarMensaje() {
        System.out.println("-----------   CANAL EMAIL---------------");
        System.out.println("Destinatario =" + getDestinario());
        System.out.println("" + getTexto());
    }
}
