import java.time.LocalDate;

public class Producto {
    private String tipo;
    private LocalDate vencimiento;
    private int cantidad;

    public Producto(String tipo, LocalDate vencimiento, int cantidad) {
        this.tipo = tipo;
        this.vencimiento = vencimiento;
        this.cantidad = cantidad;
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
    }
}
