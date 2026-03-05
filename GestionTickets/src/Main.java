import java.util.Scanner;

//Hecho por:
//David Navarro Shing

public class Main {

    static ColaPrioridad colaPendientes = new ColaPrioridad();
    static ListaEnlazada listaResueltos = new ListaEnlazada();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n--- Menu Principal ---");
            System.out.println("1. Menu usuario");
            System.out.println("2. Menu administrador");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1 -> menuUsuario();
                case 2 -> menuAdministrador();
                case 0 -> System.out.println("Hasta luego.");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }

    static void menuUsuario() {
        int opcion;
        do {
            System.out.println("\n--- Menu Usuario ---");
            System.out.println("1. Crear ticket");
            System.out.println("2. Buscar ticket resuelto");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");
            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1 -> crearTicket();
                case 2 -> buscarTicket();
                case 0 -> {}
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }

    static void crearTicket() {
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        System.out.print("Descripcion: ");
        String descripcion = scanner.nextLine();

        System.out.print("Fecha de creacion (dd/mm/yyyy): ");
        String fecha = scanner.nextLine();

        Ticket t = new Ticket(nombre, descripcion, fecha);
        colaPendientes.encolar(t);

        System.out.println("Ticket creado. Su ID es: " + t.getId());
    }

    static void buscarTicket() {
        System.out.print("Ingrese el ID del ticket: ");
        int id = Integer.parseInt(scanner.nextLine());

        Ticket t = listaResueltos.buscarPorId(id);
        if (t != null) {
            System.out.println("\n" + t);
        } else {
            System.out.println("El ticket #" + id + " esta pendiente de resolucion o no existe.");
        }
    }

    static void menuAdministrador() {
        int opcion;
        do {
            System.out.println("\n--- Menu Administrador ---");
            System.out.println("1. Ver ticket al frente de la cola");
            System.out.println("2. Resolver ticket al frente");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");
            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1 -> verFrente();
                case 2 -> resolverTicket();
                case 0 -> {}
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }

    static void verFrente() {
        Ticket t = colaPendientes.verFrente();
        if (t == null) {
            System.out.println("No hay tickets pendientes.");
        } else {
            System.out.println("\n" + t);
        }
    }

    static void resolverTicket() {
        if (colaPendientes.estaVacia()) {
            System.out.println("No hay tickets pendientes.");
            return;
        }

        System.out.print("Fecha de resolucion (dd/mm/yyyy): ");
        String fecha = scanner.nextLine();

        Ticket t = colaPendientes.desencolar();
        t.resolver(fecha);
        listaResueltos.agregar(t);
        System.out.println("Ticket #" + t.getId() + " resuelto.");
    }
}