public class Voluntario extends Usuario {
    private String vehiculo;
    private String disponibilidad;

    public Voluntario(String nombre, String correo, String telefono, String direccion,
                      String vehiculo, String disponibilidad) {
        super(nombre, correo, telefono, direccion);
        this.vehiculo = vehiculo;
        this.disponibilidad = disponibilidad;
    }

    public String getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(String vehiculo) {
        this.vehiculo = vehiculo;
    }

    public String getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(String disponibilidad) {
        this.disponibilidad = disponibilidad;
    }
}
