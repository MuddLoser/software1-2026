public class DetalleSolicitud {
    private int cantidadSolicitada;
    private Producto producto;

    public DetalleSolicitud(Producto producto, int cantidadSolicitada) {
        this.producto = producto;
        this.cantidadSolicitada = cantidadSolicitada;
    }

    public boolean validarYDescontarStock() {
        if (producto == null || !producto.verificarDisponibilidad(cantidadSolicitada)) {
            return false;
        }
        producto.descontarCantidad(cantidadSolicitada);
        return true;
    }

    public boolean esDeDonacionDisponible() {
        return producto != null && producto.estaDisponible();
    }

    public Donacion obtenerDonacionDisponible() {
        if (esDeDonacionDisponible()) {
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

    public void setProducto(Producto producto) {
        this.producto = producto;
    }
}
