import java.util.Scanner;

public class ListaDobleEnlazada {
    Nodo cabeza;
    Nodo cola;
    Nodo actual;

    public ListaDobleEnlazada() {
        agregarPorDefecto();
    }

    public void agregarPorUsuario() {
        Scanner sc = new Scanner(System.in);
        System.out.println("=======Agrega los datos del canal=======\n");

        System.out.print("Nombre del canal: ");
        String nombre = sc.nextLine();

        System.out.print("Cantidad de suscriptores: ");
        int suscriptores = sc.nextInt();
        sc.nextLine();

        System.out.print("Cantidad de videos: ");
        int videos = sc.nextInt();
        sc.nextLine();

        System.out.print("Vistas totales (formato, ej: 34M, 1.3B): ");
        String vistas = sc.nextLine();

        System.out.print("Descripción: ");
        String descripcion = sc.nextLine();

        Nodo nuevo = new Nodo(nombre, suscriptores, videos, vistas, descripcion);
        agregarOrdenado(nuevo);
    }

    public void agregarPorDefecto() {
        agregarOrdenado(new Nodo("Luisito Comunica", 45200000, 1452, "11.1B", "Vlogs de viajes, cultura y gastronomía."));
        agregarOrdenado(new Nodo("AuronPlay", 29100000, 403, "4.27B", "Comedia, críticas y contenido humorístico."));
        agregarOrdenado(new Nodo("Dross", 24100000, 1905, "6.9B", "Misterio, terror y curiosidades."));
        agregarOrdenado(new Nodo("Wild Project", 6870000, 8804, "4.12B", "Entrevistas y conversaciones con invitados."));
        agregarOrdenado(new Nodo("Fusgo", 1600000, 186, "310M", "Misterios, casos perturbadores y narraciones de historias."));
    }

    public void agregarOrdenado(Nodo nuevo) {
        if (cabeza == null && cola == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual != null) {
                if (nuevo.suscriptores > actual.suscriptores) {
                    nuevo.next = actual;
                    nuevo.prev = actual.prev;
                    if (actual.prev != null) {
                        actual.prev.next = nuevo;
                    } else {
                        cabeza = nuevo;
                    }
                    actual.prev = nuevo;
                    return;
                }
                actual = actual.next;
            }
            cola.next = nuevo;
            nuevo.prev = cola;
            cola = nuevo;
        }
    }

    public void imprimirLista() {
        if (cabeza == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        Nodo actual = cabeza;
        System.out.println("\n===== Canales de YouTube =====");
        while (actual != null) {
            System.out.println("Nombre: " + actual.nombre);
            System.out.println("Suscriptores: " + actual.suscriptores);
            System.out.println("Videos: " + actual.videos);
            System.out.println("Vistas: " + actual.vistas);
            System.out.println("Descripción: " + actual.descripcion);
            System.out.println("---------------------------");
            actual = actual.next;
        }
    }

    public void eliminarPorNombre(String nombre) {
        if (cabeza == null) {
            System.out.println("La lista está vacía. No hay nada que eliminar.");
            return;
        }

        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.nombre.equalsIgnoreCase(nombre)) {
                if (actual.prev != null) {
                    actual.prev.next = actual.next;
                } else {
                    cabeza = actual.next;
                }

                if (actual.next != null) {
                    actual.next.prev = actual.prev;
                } else {
                    cola = actual.prev;
                }

                System.out.println("Canal \"" + nombre + "\" eliminado con éxito.");
                return;
            }
            actual = actual.next;
        }

        System.out.println("No se encontró un canal con el nombre \"" + nombre + "\".");
    }
}
