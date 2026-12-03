public abstract class CanalMensajeria {
    private String texto;
    private String destinario;
    public CanalMensajeria(String texto, String destinario) {
        this.texto = texto;
        this.destinario = destinario;
    }

    public String getTexto() {
        return texto;
    }
    public String getDestinario() {
        return destinario;
    }
    public abstract void enviarMensaje();

}
