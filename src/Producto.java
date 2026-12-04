import java.time.LocalDate;

public class Producto {
    private String tipo;
    private LocalDate vencimiento;
    private int cantidad;
    private boolean disponible;
    private Donacion donacion;

    public Producto(String tipo, LocalDate vencimiento, int cantidad) {
        this.tipo = tipo;
        this.vencimiento = vencimiento;
        this.cantidad = cantidad;
        this.disponible = cantidad > 0;
    }

    public Producto(String tipo, LocalDate vencimiento, int cantidad, Donacion donacion) {
        this(tipo, vencimiento, cantidad);
        setDonacion(donacion);
    }

    public boolean verificarDisponibilidad(int cantidadRequerida) {
        return estaDisponible() && cantidadRequerida > 0 && this.cantidad >= cantidadRequerida;
    }

    public void descontarCantidad(int cantidadRequerida) {
        if (!verificarDisponibilidad(cantidadRequerida)) {
            throw new IllegalArgumentException("Cantidad no disponible para el producto: " + tipo);
        }
        this.cantidad -= cantidadRequerida;
        actualizarEstado();
    }

    public void actualizarEstado() {
        boolean donacionActiva = (donacion == null) || donacion.estaDisponible();
        this.disponible = this.cantidad > 0 && donacionActiva;
    }

    public boolean estaDisponible() {
        boolean donacionActiva = (donacion == null) || donacion.estaDisponible();
        return this.disponible && this.cantidad > 0 && donacionActiva;
    }

    public Donacion getDonacion() {
        return donacion;
    }

    public void setDonacion(Donacion donacion) {
        this.donacion = donacion;
        actualizarEstado();
        if (donacion != null && !donacion.getProductos().contains(this)) {
            donacion.agregarProducto(this);
        }
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDate getVencimiento() {
        return vencimiento;
    }

    public void setVencimiento(LocalDate vencimiento) {
        this.vencimiento = vencimiento;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        actualizarEstado();
    }
}
