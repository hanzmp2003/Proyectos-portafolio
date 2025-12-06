import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);

    public void menu() {
        int opcion = 0;

        ListaDobleEnlazada lde = new ListaDobleEnlazada();

        while (opcion != 3) {
            System.out.println("\n¡Hola! Elije el programa de tu preferencia.\n==========MENU==========");
            System.out.println("1-) Iniciar laberinto");
            System.out.println("2-) Iniciar menú de canales de YouTube");
            System.out.println("3-) Salir");

            System.out.print("Ingrese una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("\n¡Bienvenido/a a RutaFácil!\nAquí puedes encontrar la mejor ruta de laberintos...\n");
                    Laberintos lab = new Laberintos();
                    System.out.println("Mapa A:");
                    lab.recorrerLaberintoBacktracking(lab.mapaA);
                    System.out.println("Mapa B:");
                    lab.recorrerLaberintoBacktracking(lab.mapaB);
                    System.out.println("Mapa C:");
                    lab.recorrerLaberintoBacktracking(lab.mapaC);
                    System.out.println("Mapa D:");
                    lab.recorrerLaberintoBacktracking(lab.mapaD);
                    System.out.println("======¡Todos los caminos fueron completados!======");
                    break;

                case 2:
                    int opcion2 = 0;

                    while (opcion2 != 4) {
                        System.out.println("\n¡Bienvenido/a al menú de las subscripciones!");
                        System.out.println("1-) Consultar canales");
                        System.out.println("2-) Desuscribirse (eliminar canal)");
                        System.out.println("3-) Suscribirse (agregar canal)");
                        System.out.println("4-) Salir");
                        System.out.print("Ingrese una opción: ");
                        opcion2 = sc.nextInt();
                        sc.nextLine(); 

                        switch (opcion2) {
                            case 1:
                                lde.imprimirLista();
                                break;
                            case 2:
                                System.out.print("Ingrese el nombre del canal a eliminar: ");
                                String nombreEliminar = sc.nextLine();
                                lde.eliminarPorNombre(nombreEliminar);
                                break;
                            case 3:
                                lde.agregarPorUsuario();
                                break;
                            case 4:
                                System.out.println("Saliendo del submenú de canales...");
                                break;
                            default:
                                System.out.println("Opción inválida. Intente de nuevo.");
                                break;
                        }
                    }
                    break; 

                case 3:
                    System.out.println("\n¡Gracias por usar el programa! ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Error: ingrese un número válido.");
            }
        }
    }
}
