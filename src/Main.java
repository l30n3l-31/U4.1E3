import java.util.List;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        List <CanalMensajeria> mensajes = new ArrayList<>();

        mensajes.add(new CanalEmail("Jorge Albañil", "Venga a cobrar el sueldo..."));
        mensajes.add(new CanalPush("Recepcionista", "Llegara el un pedido a las 22"));

        ServicioNotificaciones servicio = new ServicioNotificaciones();
        servicio.enviarMensaje(mensajes);




    }
}
