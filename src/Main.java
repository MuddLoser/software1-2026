import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final List<Donante> donantes = new ArrayList<>();
    private static final List<Organizacion> organizaciones = new ArrayList<>();
    private static final List<Voluntario> voluntarios = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        cargarDatosIniciales();

        int opcion = -1;
        while (opcion != 0) {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    verEstadoSistema();
                    break;
                case 2:
                    registrarUsuario();
                    break;
                case 3:
                    publicarDonacion();
                    break;
                case 4:
                    solicitarDonacionOrganizacion();
                    break;
                case 5:
                    consultarDonaciones();
                    break;
                case 6:
                    gestionarRutaVoluntario();
                    break;
                case 0:
                    System.out.println("Cerrando prototipo.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        scanner.close();
    }

    private static void cargarDatosIniciales() {
        Donante d1 = new Donante("Supermercado Central", "contacto@central.cl", "911111111", "Av. O'Higgins 450", "Supermercado", "09:00 - 20:00");
        Donante d2 = new Donante("Panadería El Trigo", "ventas@eltrigo.cl", "922222222", "Calle Barros Arana 820", "Panadería", "08:00 - 18:00");

        Donacion don1 = new Donacion(LocalDate.now(), LocalTime.of(14, 0), LocalTime.of(18, 0), d1);
        new Producto("Arroz 1kg", LocalDate.now().plusDays(30), 20, don1);
        new Producto("Leche entera 1L", LocalDate.now().plusDays(7), 12, don1);

        Donacion don2 = new Donacion(LocalDate.now(), LocalTime.of(16, 0), LocalTime.of(19, 0), d2);
        new Producto("Pan amasado (bolsa 10u)", LocalDate.now().plusDays(2), 15, don2);

        donantes.add(d1);
        donantes.add(d2);

        Organizacion org1 = new Organizacion("Comedor Solidario Centro", "comedor@solidario.cl", "933333333", "Av. O'Higgins 450", "Comedor comunitario", "10:00 - 19:00", 85);
        Organizacion org2 = new Organizacion("Hogar San José", "contacto@hogarsanjose.cl", "944444444", "Los Carrera 1200", "Hogar de acogida", "08:00 - 21:00", 40);
        organizaciones.add(org1);
        organizaciones.add(org2);

        Voluntario v1 = new Voluntario("Carlos Muñoz", "carlos.m@mail.com", "955555555", "Freire 310", "Furgón utilitario", true);
        Voluntario v2 = new Voluntario("Valentina Soto", "vale.soto@mail.com", "966666666", "Chacabuco 900", "Automóvil sedán", true);
        voluntarios.add(v1);
        voluntarios.add(v2);
    }

    private static void mostrarMenu() {
        System.out.println("\n================ SISTEMA DE DONACIÓN DE ALIMENTOS ================");
        System.out.println("1. Ver estado completo del sistema (Usuarios, Donaciones, Solicitudes, Rutas)");
        System.out.println("2. Registrar nuevo usuario (Donante / Organización / Voluntario)");
        System.out.println("3. [Donante] Publicar nueva donación con productos");
        System.out.println("4. [Organización] Solicitar donación de producto (DS 1)");
        System.out.println("5. [Organización] Consultar donaciones (DS 2)");
        System.out.println("6. [Voluntario] Crear ruta y asignar solicitudes");
        System.out.println("0. Salir");
        System.out.println("==================================================================");
    }

    private static void verEstadoSistema() {
        System.out.println("\n--- DONANTES Y DONACIONES ---");
        for (Donante d : donantes) {
            System.out.println("* " + d.getNombre() + " [" + d.getTipo() + "] | Dir: " + d.getDireccion() + " | Horario: " + d.getHorario());
            for (Donacion don : d.getDonaciones()) {
                System.out.println("   -> Donación (" + don.getFechaPublicacion() + ", retiro " + don.getInicioVentanaRetiro() + "-" + don.getFinVentanaRetiro() + ") | Estado: " + don.getEstado());
                for (Producto p : don.getProductos()) {
                    System.out.println("      - " + p.getTipo() + " | Stock: " + p.getCantidad() + " | Vence: " + p.getVencimiento() + " | Vigente/Stock: " + p.tieneStockYVigente());
                }
            }
        }

        System.out.println("\n--- ORGANIZACIONES Y SOLICITUDES ---");
        for (Organizacion o : organizaciones) {
            System.out.println("* " + o.getNombre() + " [" + o.getTipo() + ", " + o.getCantidadMiembros() + " miembros] | Dir: " + o.getDireccion());
            for (Solicitud s : o.getSolicitudes()) {
                System.out.println("   -> Solicitud Fecha: " + s.getFecha() + " | Estado: " + s.getEstado() + " | Comprobantes emitidos: " + s.getComprobantes().size());
                for (DetalleSolicitud det : s.getDetalles()) {
                    System.out.println("      - Detalle: " + det.getProducto().getTipo() + " x" + det.getCantidadSolicitada()
                            + " (Donante: " + det.getProducto().getDonacion().getDonante().getNombre() + ")");
                }
            }
        }

        System.out.println("\n--- VOLUNTARIOS Y RUTAS ---");
        for (Voluntario v : voluntarios) {
            System.out.println("* " + v.getNombre() + " | Vehículo: " + v.getVehiculo() + " | Disponible: " + v.isDisponibilidad());
            for (Ruta r : v.getRutas()) {
                System.out.println("   -> Ruta [" + r.getInicio() + " - " + r.getFin() + "] | Solicitudes asignadas: " + r.getSolicitudes().size());
            }
        }
    }

    private static void registrarUsuario() {
        System.out.println("\nTipo de usuario: 1. Donante | 2. Organización | 3. Voluntario");
        int tipoUsr = leerEntero("Opción: ");

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Correo: ");
        String correo = scanner.nextLine();
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        System.out.print("Dirección: ");
        String direccion = scanner.nextLine();

        switch (tipoUsr) {
            case 1:
                System.out.print("Tipo de donante (ej. Restaurante, Feria): ");
                String tipoDon = scanner.nextLine();
                System.out.print("Horario de atención: ");
                String horarioDon = scanner.nextLine();
                donantes.add(new Donante(nombre, correo, telefono, direccion, tipoDon, horarioDon));
                System.out.println("Donante registrado.");
                break;
            case 2:
                System.out.print("Tipo de organización (ej. Comedor, Fundación): ");
                String tipoOrg = scanner.nextLine();
                System.out.print("Horario de recepción: ");
                String horarioOrg = scanner.nextLine();
                int miembros = leerEntero("Cantidad de miembros: ");
                organizaciones.add(new Organizacion(nombre, correo, telefono, direccion, tipoOrg, horarioOrg, miembros));
                System.out.println("Organización registrada.");
                break;
            case 3:
                System.out.print("Vehículo: ");
                String vehiculo = scanner.nextLine();
                voluntarios.add(new Voluntario(nombre, correo, telefono, direccion, vehiculo, true));
                System.out.println("Voluntario registrado.");
                break;
            default:
                System.out.println("Tipo inválido.");
        }
    }

    private static void publicarDonacion() {
        Donante donante = seleccionarDonante();
        if (donante == null) return;

        LocalTime inicio = leerHora("Hora inicio ventana retiro (HH:mm): ");
        LocalTime fin = leerHora("Hora fin ventana retiro (HH:mm): ");

        Donacion nuevaDonacion = new Donacion(LocalDate.now(), inicio, fin, donante);

        boolean agregarMas = true;
        while (agregarMas) {
            System.out.print("Nombre/Tipo del producto: ");
            String tipoProd = scanner.nextLine();
            LocalDate vencimiento = leerFecha("Fecha de vencimiento (AAAA-MM-DD): ");
            int cantidad = leerEntero("Cantidad disponible: ");

            new Producto(tipoProd, vencimiento, cantidad, nuevaDonacion);

            System.out.print("¿Agregar otro producto a esta donación? (s/n): ");
            agregarMas = scanner.nextLine().trim().equalsIgnoreCase("s");
        }

        System.out.println("Donación publicada con estado: " + nuevaDonacion.getEstado());
    }

    private static void solicitarDonacionOrganizacion() {
        Organizacion org = seleccionarOrganizacion();
        if (org == null) return;

        List<Producto> catalogo = new ArrayList<>();
        System.out.println("\nProductos registrados en el sistema:");
        int idx = 1;
        for (Donante d : donantes) {
            for (Donacion don : d.getDonaciones()) {
                for (Producto p : don.getProductos()) {
                    catalogo.add(p);
                    System.out.println(idx + ". " + p.getTipo() + " | Stock: " + p.getCantidad()
                            + " | Vence: " + p.getVencimiento()
                            + " | Estado Donación: " + don.getEstado()
                            + " | Donante: " + d.getNombre());
                    idx++;
                }
            }
        }

        if (catalogo.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        int sel = leerEntero("Seleccione número de producto: ") - 1;
        if (sel < 0 || sel >= catalogo.size()) {
            System.out.println("Selección fuera de rango.");
            return;
        }

        Producto prodSeleccionado = catalogo.get(sel);
        int cantidad = leerEntero("Cantidad a solicitar: ");

        Comprobante comp = org.solicitarDonacion(prodSeleccionado, cantidad);

        if (comp != null) {
            System.out.println("Solicitud exitosa. Comprobante emitido con fecha: " + comp.getFecha());
            System.out.println("Stock restante del producto: " + prodSeleccionado.getCantidad()
                    + " | Estado de la donación: " + prodSeleccionado.getDonacion().getEstado());
        } else {
            System.out.println("Indisponibilidad: stock insuficiente o producto vencido. Solicitud rechazada.");
        }
    }

    private static void consultarDonaciones() {
        Organizacion org = seleccionarOrganizacion();
        if (org == null) return;

        double radioKm = leerDouble("Ingrese radio de búsqueda (km): ");

        List<Donacion> cercanas = org.consultarDonaciones(radioKm);

        System.out.println("\nDonaciones disponibles asociadas a solicitudes de " + org.getNombre() + " dentro de " + radioKm + " km:");
        if (cercanas.isEmpty()) {
            System.out.println("No se encontraron donaciones disponibles dentro del radio indicado.");
        } else {
            for (Donacion d : cercanas) {
                System.out.println("- Donante: " + d.getDonante().getNombre()
                        + " | Dirección: " + d.getDonante().getDireccion()
                        + " | Ventana retiro: " + d.getInicioVentanaRetiro() + " - " + d.getFinVentanaRetiro());
            }
        }
    }

    private static void gestionarRutaVoluntario() {
        Voluntario vol = seleccionarVoluntario();
        if (vol == null) return;

        if (!vol.isDisponibilidad()) {
            System.out.println("El voluntario seleccionado figura como no disponible.");
            return;
        }

        List<Solicitud> pendientes = new ArrayList<>();
        for (Organizacion o : organizaciones) {
            for (Solicitud s : o.getSolicitudes()) {
                if ("Pendiente".equalsIgnoreCase(s.getEstado())) {
                    pendientes.add(s);
                }
            }
        }

        if (pendientes.isEmpty()) {
            System.out.println("No hay solicitudes en estado 'Pendiente' para asignar a ruta.");
            return;
        }

        LocalTime inicio = leerHora("Hora inicio de ruta (HH:mm): ");
        LocalTime fin = leerHora("Hora fin de ruta (HH:mm): ");
        Ruta ruta = new Ruta(inicio, fin);

        System.out.println("\nSolicitudes pendientes:");
        for (int i = 0; i < pendientes.size(); i++) {
            Solicitud s = pendientes.get(i);
            System.out.println((i + 1) + ". Fecha: " + s.getFecha() + " | Detalles: " + s.getDetalles().size());
        }

        int sel = leerEntero("Seleccione solicitud para agregar a la ruta: ") - 1;
        if (sel >= 0 && sel < pendientes.size()) {
            Solicitud elegida = pendientes.get(sel);
            ruta.agregarSolicitud(elegida);
            elegida.setEstado("En Ruta");
            vol.asignarRuta(ruta);

            System.out.print("¿Marcar voluntario como ocupado (disponibilidad = false)? (s/n): ");
            if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
                vol.setDisponibilidad(false);
            }
            System.out.println("Ruta creada y asignada a " + vol.getNombre() + ".");
        } else {
            System.out.println("Selección inválida.");
        }
    }

    private static Donante seleccionarDonante() {
        if (donantes.isEmpty()) return null;
        System.out.println("\nSeleccione Donante:");
        for (int i = 0; i < donantes.size(); i++) {
            System.out.println((i + 1) + ". " + donantes.get(i).getNombre() + " (" + donantes.get(i).getDireccion() + ")");
        }
        int idx = leerEntero("Opción: ") - 1;
        return (idx >= 0 && idx < donantes.size()) ? donantes.get(idx) : null;
    }

    private static Organizacion seleccionarOrganizacion() {
        if (organizaciones.isEmpty()) return null;
        System.out.println("\nSeleccione Organización:");
        for (int i = 0; i < organizaciones.size(); i++) {
            System.out.println((i + 1) + ". " + organizaciones.get(i).getNombre() + " (" + organizaciones.get(i).getDireccion() + ")");
        }
        int idx = leerEntero("Opción: ") - 1;
        return (idx >= 0 && idx < organizaciones.size()) ? organizaciones.get(idx) : null;
    }

    private static Voluntario seleccionarVoluntario() {
        if (voluntarios.isEmpty()) return null;
        System.out.println("\nSeleccione Voluntario:");
        for (int i = 0; i < voluntarios.size(); i++) {
            System.out.println((i + 1) + ". " + voluntarios.get(i).getNombre() + " (" + voluntarios.get(i).getVehiculo() + " - Disp: " + voluntarios.get(i).isDisponibilidad() + ")");
        }
        int idx = leerEntero("Opción: ") - 1;
        return (idx >= 0 && idx < voluntarios.size()) ? voluntarios.get(idx) : null;
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número decimal válido.");
            }
        }
    }

    private static LocalTime leerHora(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return LocalTime.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido. Use HH:mm (ejemplo: 14:30).");
            }
        }
    }

    private static LocalDate leerFecha(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido. Use AAAA-MM-DD (ejemplo: 2026-12-15).");
            }
        }
    }
}