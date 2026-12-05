import java.time.LocalDate;

public class Producto {
    private String tipo;
    private LocalDate vencimiento;
    private int cantidad;
    private Donacion donacion;

    public Producto(String tipo, LocalDate vencimiento, int cantidad, Donacion donacion) {
        this.tipo = tipo;
        this.vencimiento = vencimiento;
        this.cantidad = cantidad;
        this.donacion = donacion;
        if (donacion != null) {
            donacion.agregarProducto(this);
        }
    }

    public boolean tieneStockYVigente() {
        return this.cantidad > 0 && this.vencimiento != null && !this.vencimiento.isBefore(LocalDate.now());
    }

    public boolean verificarDisponibilidad(int cantidad) {
        return cantidad > 0 && this.cantidad >= cantidad && tieneStockYVigente();
    }

    public void descontarCantidad(int cantidad) {
        if (!verificarDisponibilidad(cantidad)) {
            throw new IllegalArgumentException("Cantidad no disponible para el producto: " + tipo);
        }
        this.cantidad -= cantidad;
        if (this.cantidad == 0 && this.donacion != null) {
            this.donacion.actualizarEstado();
        }
    }

    public boolean esDeDonacionDisponible() {
        return this.donacion != null && this.donacion.estaDisponible();
    }

    public Donacion getDonacion() {
        return donacion;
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
        if (this.cantidad == 0 && this.donacion != null) {
            this.donacion.actualizarEstado();
        }
    }
}