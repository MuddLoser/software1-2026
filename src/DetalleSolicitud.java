public class DetalleSolicitud {
    private int cantidadSolicitada;
    private Producto producto;

    public DetalleSolicitud(Producto prod, int cantidad) {
        this.producto = prod;
        this.cantidadSolicitada = cantidad;
    }

    public boolean validarYDescontarStock() {
        if (producto != null && producto.verificarDisponibilidad(cantidadSolicitada)) {
            producto.descontarCantidad(cantidadSolicitada);
            return true;
        }
        return false;
    }

    public Donacion obtenerDonacionDisponible() {
        if (producto != null && producto.esDeDonacionDisponible()) {
            return producto.getDonacion();
        }
        return null;
    }

    public int getCantidadSolicitada() {
        return cantidadSolicitada;
    }

    public void setCantidadSolicitada(int cantidadSolicitada) {
        this.cantidadSolicitada = cantidadSolicitada;
    }

    public Producto getProducto() {
        return producto;
    }
}