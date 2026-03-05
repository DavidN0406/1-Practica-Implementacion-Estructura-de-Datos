public class Ticket {

    //Atributos
    private static int cantidad = 0;
    private int id;
    private String nombreCompleto;
    private String descripcion;
    private String fechaCreacion;
    private String fechaResolucion;

    //Metodos

    //Constructor
    public Ticket(String nombreCompleto, String descripcion, String fechaCreacion) {
        cantidad++;
        this.id = cantidad;
        this.nombreCompleto = nombreCompleto;
        this.descripcion = descripcion;
        this.fechaCreacion = fechaCreacion;
        this.fechaResolucion = null;
    }

    public void resolver(String fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }

    //Getters y Setters
    public static int getCantidad() {
        return cantidad;
    }

    public static void setCantidad(int cantidad) {
        Ticket.cantidad = cantidad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getFechaResolucion() {
        return fechaResolucion;
    }

    public void setFechaResolucion(String fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nUsuario: " + nombreCompleto +
                "\nDescripcion: " + descripcion +
                "\nFecha creacion: " + fechaCreacion +
                "\nFecha resolucion: " + (fechaResolucion != null ? fechaResolucion : "Pendiente");
    }



}