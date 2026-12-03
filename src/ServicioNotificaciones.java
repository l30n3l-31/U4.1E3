import java.util.List;
public class ServicioNotificaciones {
    public void enviarMensaje(List<CanalMensajeria> mensajes) {
        for (CanalMensajeria m : mensajes) {
            m.enviarMensaje();
            System.out.println("Mensaje Enviado...");
        }

    }

}
