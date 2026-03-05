public class ColaPrioridad {

    private static class Nodo {
        Ticket ticket;
        Nodo siguiente;

        Nodo(Ticket ticket) {
            this.ticket = ticket;
            this.siguiente = null;
        }
    }

    private Nodo frente;
    private int tamaño;

    public ColaPrioridad() {
        frente = null;
        tamaño = 0;
    }

    public void encolar(Ticket ticket) {
        Nodo nuevo = new Nodo(ticket);
        if (frente == null) {
            frente = nuevo;
        } else {
            Nodo actual = frente;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamaño++;
    }

    public Ticket verFrente() {
        if (estaVacia()) return null;
        return frente.ticket;
    }

    public Ticket desencolar() {
        if (estaVacia()) return null;
        Ticket ticket = frente.ticket;
        frente = frente.siguiente;
        tamaño--;
        return ticket;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int getTamaño() {
        return tamaño;
    }
}
