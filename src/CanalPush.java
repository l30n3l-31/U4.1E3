public class CanalPush extends CanalMensajeria{
    public CanalPush(String destinario, String mensaje) {

        super(destinario, mensaje);
    }
    @Override
    public void enviarMensaje() {
        System.out.println("-----------   CANAL  PUSH---------------");
        System.out.println("Destinatario =" + getDestinario());
        System.out.println("" + getTexto());
    }
}
