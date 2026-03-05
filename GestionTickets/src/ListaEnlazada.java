public class ListaEnlazada {

    private static class Nodo {
        Ticket ticket;
        Nodo siguiente;

        Nodo(Ticket ticket) {
            this.ticket = ticket;
            this.siguiente = null;
        }
    }

    private Nodo cabeza;
    private int tamaño;

    public ListaEnlazada() {
        cabeza = null;
        tamaño = 0;
    }

    public void agregar(Ticket ticket) {
        Nodo nuevo = new Nodo(ticket);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamaño++;
    }

    public Ticket buscarPorId(int id) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.ticket.getId() == id) {
                return actual.ticket;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamaño() {
        return tamaño;
    }
}
