class Nodo {
    String nombre;
    int suscriptores;
    int videos;
    String vistas;
    String descripcion;
    Nodo next;
    Nodo prev;

    public Nodo(String nombre, int suscriptores, int videos, String vistas, String descripcion) {
        this.nombre = nombre;
        this.suscriptores = suscriptores;
        this.videos = videos;
        this.vistas = vistas;
        this.descripcion = descripcion;
        this.next = null;
        this.prev = null;
    }
}
