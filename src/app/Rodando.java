package app;

import model.Actividad;
import model.Ruta;
import model.Usuario;
import util.Algoritmos;
import util.Persistencia;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Clase principal de Rodando.
 * Gestiona el login, el menú y toda la lógica de la red social.
 */
public class Rodando {

    // ===== DATOS =====
    private ArrayList<Usuario> usuarios;
    private ArrayList<Ruta> rutas;
    private ArrayList<Actividad> actividades;
    private Usuario usuarioActivo;
    private Scanner scanner;

    // ===== CONSTRUCTOR =====
    public Rodando() {
        scanner = new Scanner(System.in);
        cargarDatos();
    }

    // =====================================================================
    // INICIO
    // =====================================================================

    /** Punto de entrada de la app. */
    public void iniciar() {
        mostrarBienvenida();
        boolean corriendo = true;
        while (corriendo) {
            if (usuarioActivo == null) {
                corriendo = menuSesion();
            } else {
                menuPrincipal();
            }
        }
        guardarDatos();
        System.out.println("\n  Hasta pronto! Sigue pedaleando :)");
    }

    private void mostrarBienvenida() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║          R O D A N D O               ║");
        System.out.println("║    Red Social de Ciclistas v1.0      ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    // =====================================================================
    // MENÚ DE SESIÓN (antes del login)
    // =====================================================================

    /**
     * Muestra opciones de login y registro.
     * Retorna false cuando el usuario elige salir.
     */
    private boolean menuSesion() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  1. Iniciar sesion                   ║");
        System.out.println("║  2. Registrarse                      ║");
        System.out.println("║  0. Salir                            ║");
        System.out.println("╚══════════════════════════════════════╝");
        int opc = leerEntero("  Opcion: ");
        switch (opc) {
            case 1:
                login();
                break;
            case 2:
                registrarUsuario();
                break;
            case 0:
                return false;
            default:
                System.out.println("  Opcion invalida.");
        }
        return true;
    }

    // =====================================================================
    // LOGIN Y REGISTRO
    // =====================================================================

    private void login() {
        System.out.println("\n  -- INICIAR SESION --");
        String nombre = leerTexto("  Usuario:    ");
        String contrasena = leerTexto("  Contrasena: ");

        for (Usuario u : usuarios) {
            if (u.getNombre().equalsIgnoreCase(nombre)
                    && u.getContrasena().equals(contrasena)) {
                usuarioActivo = u;
                System.out.println("  Bienvenido, " + u.getNombre() + "!");
                return;
            }
        }
        System.out.println("  Usuario o contrasena incorrectos.");
    }

    private void registrarUsuario() {
        System.out.println("\n  -- REGISTRO --");
        String nombre = leerTexto("  Nombre de usuario: ");

        if (buscarUsuarioPorNombre(nombre) != null) {
            System.out.println("  Ese nombre ya esta en uso.");
            return;
        }

        String contrasena = leerTexto("  Contrasena:        ");
        int edad = leerEntero("  Edad:              ");
        String ciudad = leerTexto("  Ciudad:            ");

        Usuario nuevo = new Usuario(nombre, contrasena, edad, ciudad);

        // Elegir tipos de ciclismo (puede seleccionar varios)
        System.out.println("  Tipos de ciclismo (puede elegir varios):");
        System.out.println("  1.Ruta  2.MTB  3.Gravel  4.Urbano  0.Listo");
        boolean eligiendo = true;
        while (eligiendo) {
            int t = leerEntero("  Agregar tipo: ");
            switch (t) {
                case 1:
                    nuevo.agregarTipo("ruta");
                    System.out.println("  + Ruta agregada");
                    break;
                case 2:
                    nuevo.agregarTipo("mtb");
                    System.out.println("  + MTB agregado");
                    break;
                case 3:
                    nuevo.agregarTipo("gravel");
                    System.out.println("  + Gravel agregado");
                    break;
                case 4:
                    nuevo.agregarTipo("urbano");
                    System.out.println("  + Urbano agregado");
                    break;
                case 0:
                    eligiendo = false;
                    break;
                default:
                    System.out.println("  Opcion invalida.");
            }
        }

        usuarios.add(nuevo);
        usuarioActivo = nuevo;
        System.out.println("  Usuario creado. Bienvenido a Rodando, " + nombre + "!");
    }

    // =====================================================================
    // MENÚ PRINCIPAL
    // =====================================================================

    private void menuPrincipal() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.printf("║  Hola, %-29s ║%n", usuarioActivo.getNombre());
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  1. Registrar nuevo usuario          ║");
        System.out.println("║  2. Añadir ruta                      ║");
        System.out.println("║  3. Conectar con otro ciclista       ║");
        System.out.println("║  4. Visualizar datos                 ║");
        System.out.println("║  5. Buscar ciclista                  ║");
        System.out.println("║  6. Listar ciclistas                 ║");
        System.out.println("║  7. Listar rutas                     ║");
        System.out.println("║  8. Registrar actividad              ║");
        System.out.println("║  9. Leaderboard                      ║");
        System.out.println("║ 10. Guardar datos                    ║");
        System.out.println("║ 11. Cerrar sesion                    ║");
        System.out.println("║  0. Salir                            ║");
        System.out.println("╚══════════════════════════════════════╝");

        int opc = leerEntero("  Seleccione una opcion: ");
        System.out.println();
        switch (opc) {
            case 1:
                registrarUsuario();
                break;
            case 2:
                agregarRuta();
                break;
            case 3:
                conectarCiclistas();
                break;
            case 4:
                menuVisualizar();
                break;
            case 5:
                buscarCiclista();
                break;
            case 6:
                listarCiclistas();
                break;
            case 7:
                listarRutas();
                break;
            case 8:
                registrarActividad();
                break;
            case 9:
                mostrarLeaderboard();
                break;
            case 10:
                guardarDatos();
                System.out.println("  Datos guardados correctamente.");
                break;
            case 11:
                usuarioActivo = null;
                System.out.println("  Sesion cerrada.");
                break;
            case 0:
                usuarioActivo = null;
                menuSesion();
                break;
            default:
                System.out.println("  Opcion invalida.");
        }
    }

    // =====================================================================
    // OPCIÓN 2 — AÑADIR RUTA
    // =====================================================================

    private void agregarRuta() {
        System.out.println("  -- AÑADIR RUTA --");
        System.out.println("  1. Elegir ruta de Medellin");
        System.out.println("  2. Crear ruta nueva (privada)");
        int opc = leerEntero("  Opcion: ");

        if (opc == 1) {
            // Mostrar solo rutas globales
            ArrayList<Ruta> globales = new ArrayList<>();
            for (Ruta r : rutas) {
                if (r.esGlobal())
                    globales.add(r);
            }
            if (globales.isEmpty()) {
                System.out.println("  No hay rutas de Medellin cargadas.");
                return;
            }
            System.out.println("\n  Rutas de Medellin:");
            for (int i = 0; i < globales.size(); i++) {
                System.out.printf("  %2d. %s%n", i + 1, globales.get(i));
            }
            String nombre = leerTexto("  Nombre de la ruta: ");
            Ruta ruta = buscarRutaPorNombre(nombre);
            if (ruta == null) {
                System.out.println("  Ruta no encontrada.");
                return;
            }
            usuarioActivo.agregarRuta(ruta.getNombre());
            System.out.println("  Ruta '" + ruta.getNombre() + "' agregada a tus favoritas.");

        } else if (opc == 2) {
            String nombre = leerTexto("  Nombre de la ruta: ");
            String tipo = leerTipoTerreno();
            double distancia = leerDecimal("  Distancia (km): ");
            String dificultad = leerDificultad();
            Ruta nueva = new Ruta(nombre, tipo, distancia, dificultad, usuarioActivo.getNombre());
            rutas.add(nueva);
            usuarioActivo.agregarRuta(nombre);
            System.out.println("  Ruta '" + nombre + "' creada y agregada a tus favoritas.");
        }
    }

    // =====================================================================
    // OPCIÓN 3 — CONECTAR CICLISTAS
    // =====================================================================

    private void conectarCiclistas() {
        System.out.println("  -- CONECTAR CON CICLISTA --");
        if (usuarios.size() < 2) {
            System.out.println("  No hay otros ciclistas registrados aun.");
            return;
        }
        String nom2 = leerTexto("  Nombre del ciclista: ");
        Usuario u2 = buscarUsuarioPorNombre(nom2);

        if (u2 == null) {
            System.out.println("  Ciclista no encontrado.");
            return;
        }
        if (u2.getNombre().equalsIgnoreCase(usuarioActivo.getNombre())) {
            System.out.println("  No puedes conectarte contigo mismo.");
            return;
        }
        if (usuarioActivo.getAmigos().contains(u2.getNombre())) {
            System.out.println("  Ya son amigos ciclistas.");
            return;
        }
        usuarioActivo.agregarAmigo(u2.getNombre());
        u2.agregarAmigo(usuarioActivo.getNombre());
        System.out.println("  Ahora eres amigo de " + u2.getNombre() + "!");
    }

    // =====================================================================
    // OPCIÓN 4 — VISUALIZAR DATOS
    // =====================================================================

    private void menuVisualizar() {
        System.out.println("  -- VISUALIZAR --");
        System.out.println("  1. Todos los usuarios y sus rutas");
        System.out.println("  2. Mis amigos");
        System.out.println("  3. Perfil de un amigo");
        System.out.println("  4. Usuarios por tipo de ciclismo");
        System.out.println("  5. Mis estadisticas");
        int opc = leerEntero("  Opcion: ");
        System.out.println();
        switch (opc) {
            case 1:
                visualizarTodos();
                break;
            case 2:
                visualizarAmigos();
                break;
            case 3:
                verPerfilAmigo();
                break;
            case 4:
                visualizarPorTipo();
                break;
            case 5:
                visualizarEstadisticas();
                break;
            default:
                System.out.println("  Opcion invalida.");
        }
    }

    private void visualizarTodos() {
        if (usuarios.isEmpty()) {
            System.out.println("  No hay usuarios.");
            return;
        }
        System.out.println("  ====== TODOS LOS CICLISTAS ======");
        for (Usuario u : usuarios) {
            System.out.println("  " + u);
            if (!u.getRutasFavoritas().isEmpty()) {
                System.out.println("    Rutas: " + String.join(", ", u.getRutasFavoritas()));
            }
        }
    }

    private void visualizarAmigos() {
        if (usuarioActivo.getAmigos().isEmpty()) {
            System.out.println("  Aun no tienes amigos conectados.");
            return;
        }
        System.out.println("  ====== MIS AMIGOS ======");
        for (String nomAmigo : usuarioActivo.getAmigos()) {
            Usuario a = buscarUsuarioPorNombre(nomAmigo);
            if (a != null)
                System.out.println("  [*] " + a);
        }
    }

    private void verPerfilAmigo() {
        String nom = leerTexto("  Nombre del amigo: ");
        if (!usuarioActivo.getAmigos().contains(nom)) {
            System.out.println("  Solo puedes ver el perfil de tus amigos.");
            return;
        }
        Usuario a = buscarUsuarioPorNombre(nom);
        if (a == null) {
            System.out.println("  Usuario no encontrado.");
            return;
        }

        System.out.println("\n  ====== PERFIL DE " + a.getNombre().toUpperCase() + " ======");
        System.out.println("  Ciudad:    " + a.getCiudad());
        System.out.println("  Edad:      " + a.getEdad());
        System.out.println("  Tipos:     " + String.join(", ", a.getTipos()));
        System.out.printf("  KM totales:   %.1f km%n", a.getKmTotales());
        System.out.printf("  Tiempo total: %.1f horas%n", a.getTiempoTotalHoras());
        System.out.printf("  FTP:          %.0f watts%n", a.getFtp());
        System.out.printf("  Vel. promedio:%.1f km/h%n", a.getVelocidadPromedio());
        System.out.println("  Amigos:    " + a.getAmigos().size());
        if (!a.getRutasFavoritas().isEmpty()) {
            System.out.println("  Rutas:     " + String.join(", ", a.getRutasFavoritas()));
        }
    }

    private void visualizarPorTipo() {
        String[] tipos = { "ruta", "mtb", "gravel", "urbano" };
        for (String tipo : tipos) {
            boolean hay = false;
            for (Usuario u : usuarios) {
                if (u.getTipos().contains(tipo)) {
                    if (!hay) {
                        System.out.println("\n  === " + tipo.toUpperCase() + " ===");
                        hay = true;
                    }
                    System.out.println("  " + u);
                }
            }
        }
    }

    private void visualizarEstadisticas() {
        Usuario u = usuarioActivo;
        int nAct = contarActividades(u.getNombre());
        System.out.println("\n  ====== MIS ESTADISTICAS ======");
        System.out.printf("  KM totales:    %.1f km%n", u.getKmTotales());
        System.out.printf("  Tiempo total:  %.1f horas%n", u.getTiempoTotalHoras());
        System.out.printf("  FTP:           %.0f watts%n", u.getFtp());
        System.out.printf("  Vel. promedio: %.1f km/h%n", u.getVelocidadPromedio());
        System.out.printf("  Actividades:   %d%n", nAct);
        System.out.printf("  Amigos:        %d%n", u.getAmigos().size());
        System.out.printf("  Rutas:         %d%n", u.getRutasFavoritas().size());

        System.out.println("\n  Actualizar estadisticas? 1.Si  2.No");
        if (leerEntero("  Opcion: ") == 1) {
            u.setKmTotales(leerDecimal("  KM totales: "));
            u.setTiempoTotalHoras(leerDecimal("  Tiempo total (horas): "));
            u.setFtp(leerDecimal("  FTP (watts): "));
            System.out.println("  Estadisticas actualizadas.");
        }
    }

    // =====================================================================
    // OPCIÓN 5 — BUSCAR CICLISTA
    // =====================================================================

    private void buscarCiclista() {
        System.out.println("  -- BUSCAR CICLISTA --");
        System.out.println("  1. Por nombre");
        System.out.println("  2. Por ciudad");
        System.out.println("  3. Por tipo de ciclismo");
        int opc = leerEntero("  Opcion: ");
        System.out.println();
        switch (opc) {
            case 1:
                buscarPorNombre();
                break;
            case 2:
                buscarPorCiudad();
                break;
            case 3:
                buscarPorTipo();
                break;
            default:
                System.out.println("  Opcion invalida.");
        }
    }

    private void buscarPorNombre() {
        String nombre = leerTexto("  Nombre a buscar: ");
        Usuario[] arr = usuarios.toArray(new Usuario[0]);
        Algoritmos.bubbleSortPorNombre(arr);
        int idx = Algoritmos.busquedaBinariaPorNombre(arr, nombre);

        if (idx >= 0) {
            System.out.println("  Encontrado: " + arr[idx]);
        } else {
            // búsqueda parcial
            System.out.println("  No hay exacto. Resultados similares:");
            boolean hay = false;
            for (Usuario u : usuarios) {
                if (u.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                    System.out.println("  [*] " + u);
                    hay = true;
                }
            }
            if (!hay)
                System.out.println("  Ningun ciclista coincide.");
        }
    }

    private void buscarPorCiudad() {
        String ciudad = leerTexto("  Ciudad: ");
        boolean encontrado = false;
        System.out.println("  === CICLISTAS EN " + ciudad.toUpperCase() + " ===");
        for (Usuario u : usuarios) {
            if (u.getCiudad().equalsIgnoreCase(ciudad)) {
                System.out.println("  [*] " + u);
                encontrado = true;
            }
        }
        if (!encontrado)
            System.out.println("  No hay ciclistas en esa ciudad.");
    }

    private void buscarPorTipo() {
        String tipo = leerTipoCiclismo();
        boolean encontrado = false;
        System.out.println("  === CICLISTAS DE " + tipo.toUpperCase() + " ===");
        for (Usuario u : usuarios) {
            if (u.getTipos().contains(tipo)) {
                System.out.println("  [*] " + u);
                encontrado = true;
            }
        }
        if (!encontrado)
            System.out.println("  No hay ciclistas de ese tipo.");
    }

    // =====================================================================
    // OPCIÓN 6 — LISTAR CICLISTAS
    // =====================================================================

    private void listarCiclistas() {
        if (usuarios.isEmpty()) {
            System.out.println("  No hay usuarios.");
            return;
        }
        System.out.println("  Ordenar por: 1.Nombre  2.Edad  3.Tipo");
        int opc = leerEntero("  Opcion: ");

        Usuario[] arr = usuarios.toArray(new Usuario[0]);
        switch (opc) {
            case 1:
                Algoritmos.bubbleSortPorNombre(arr);
                break;
            case 2:
                Algoritmos.selectionSortPorEdad(arr);
                break;
            case 3:
                Algoritmos.bubbleSortPorTipo(arr);
                break;
            default:
                System.out.println("  Opcion invalida.");
                return;
        }

        System.out.println("\n  #   Nombre               Ciudad          Edad  KM");
        System.out.println("  " + "-".repeat(58));
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("  %-3d %-20s %-15s %-5d %.1f%n",
                    i + 1, arr[i].getNombre(), arr[i].getCiudad(),
                    arr[i].getEdad(), arr[i].getKmTotales());
        }
    }

    // =====================================================================
    // OPCIÓN 7 — LISTAR RUTAS
    // =====================================================================

    private void listarRutas() {
        if (rutas.isEmpty()) {
            System.out.println("  No hay rutas.");
            return;
        }
        System.out.println("\n  #   Nombre                       Tipo     Dist    Dificultad");
        System.out.println("  " + "-".repeat(62));
        int i = 1;
        for (Ruta r : rutas) {
            // mostrar solo globales o las propias del usuario activo
            if (r.esGlobal() || r.getPropietario().equalsIgnoreCase(usuarioActivo.getNombre())) {
                System.out.printf("  %-3d %-28s %-8s %-7.1f %s%n",
                        i++, r.getNombre(), r.getTipo(), r.getDistancia(), r.getDificultad());
            }
        }
    }

    // =====================================================================
    // OPCIÓN 8 — REGISTRAR ACTIVIDAD
    // =====================================================================

    private void registrarActividad() {
        System.out.println("  -- REGISTRAR ACTIVIDAD --");
        if (rutas.isEmpty()) {
            System.out.println("  No hay rutas disponibles.");
            return;
        }
        listarRutas();
        String nomRuta = leerTexto("  Nombre de la ruta: ");
        Ruta ruta = buscarRutaPorNombre(nomRuta);
        if (ruta == null) {
            System.out.println("  Ruta no encontrada.");
            return;
        }

        double tiempo = leerDecimal("  Tiempo en minutos: ");
        double distancia = leerDecimal("  Distancia en km (0 = usar distancia de la ruta): ");
        if (distancia <= 0)
            distancia = ruta.getDistancia();

        String fecha = LocalDate.now().toString();
        Actividad a = new Actividad(usuarioActivo.getNombre(), ruta.getNombre(),
                tiempo, distancia, fecha);
        actividades.add(a);

        // actualizar estadísticas automáticamente
        usuarioActivo.setKmTotales(usuarioActivo.getKmTotales() + distancia);
        usuarioActivo.setTiempoTotalHoras(usuarioActivo.getTiempoTotalHoras() + tiempo / 60.0);

        System.out.println("  Actividad registrada: " + a);
    }

    // =====================================================================
    // OPCIÓN 9 — LEADERBOARD
    // =====================================================================

    private void mostrarLeaderboard() {
        System.out.println("  -- LEADERBOARD --");
        if (actividades.isEmpty()) {
            System.out.println("  No hay actividades registradas.");
            return;
        }
        listarRutas();
        String nomRuta = leerTexto("  Nombre de la ruta: ");

        ArrayList<Actividad> filtradas = new ArrayList<>();
        for (Actividad a : actividades) {
            if (a.getNombreRuta().equalsIgnoreCase(nomRuta))
                filtradas.add(a);
        }
        if (filtradas.isEmpty()) {
            System.out.println("  Nadie ha completado esa ruta aun.");
            return;
        }

        Actividad[] arr = filtradas.toArray(new Actividad[0]);
        Algoritmos.bubbleSortActividades(arr);

        System.out.println("\n  === LEADERBOARD: " + nomRuta.toUpperCase() + " ===");
        System.out.println("  Pos  Ciclista             Tiempo   Distancia  Fecha");
        System.out.println("  " + "-".repeat(55));
        String[] medallas = { "[1]", "[2]", "[3]" };
        for (int i = 0; i < arr.length; i++) {
            int h = (int) (arr[i].getTiempoMinutos() / 60);
            int m = (int) (arr[i].getTiempoMinutos() % 60);
            String pos = i < 3 ? medallas[i] : String.format(" %-2d", i + 1);
            System.out.printf("  %-4s %-20s %02d:%02d    %-10.1f %s%n",
                    pos, arr[i].getNombreUsuario(), h, m,
                    arr[i].getDistanciaKm(), arr[i].getFecha());
        }
    }

    // =====================================================================
    // PERSISTENCIA
    // =====================================================================

    @SuppressWarnings("unchecked")
    private void cargarDatos() {
        Persistencia.inicializarDirectorio();
        Object[] datos = Persistencia.cargarTodo();
        usuarios = (ArrayList<Usuario>) datos[0];
        rutas = (ArrayList<Ruta>) datos[1];
        actividades = (ArrayList<Actividad>) datos[2];

        // Si es la primera vez, cargar las rutas de Medellín
        if (rutas.isEmpty())
            cargarRutasMedellin();

        System.out.printf("  %d usuarios, %d rutas, %d actividades cargadas.%n",
                usuarios.size(), rutas.size(), actividades.size());
    }

    private void guardarDatos() {
        Persistencia.guardarTodo(usuarios, rutas, actividades);
    }

    /** Carga las rutas predefinidas de Medellín y alrededores. */
    private void cargarRutasMedellin() {
        rutas.add(new Ruta("Alto de Las Palmas", "ruta", 22.5, "dificil", "GLOBAL"));
        rutas.add(new Ruta("Ciclovia El Poblado", "urbano", 8.0, "facil", "GLOBAL"));
        rutas.add(new Ruta("Rionegro - El Santuario", "ruta", 35.0, "medio", "GLOBAL"));
        rutas.add(new Ruta("Santa Elena Circular", "gravel", 28.0, "medio", "GLOBAL"));
        rutas.add(new Ruta("El Retiro - La Ceja", "ruta", 18.0, "medio", "GLOBAL"));
        rutas.add(new Ruta("MTB La Romera", "mtb", 15.0, "dificil", "GLOBAL"));
        rutas.add(new Ruta("Amalfi Descenso", "mtb", 20.0, "dificil", "GLOBAL"));
        rutas.add(new Ruta("Ciclovia Avenida El Rio", "urbano", 5.5, "facil", "GLOBAL"));
        rutas.add(new Ruta("Guarne - Marinilla", "gravel", 24.0, "medio", "GLOBAL"));
        rutas.add(new Ruta("Bello - Copacabana", "ruta", 12.0, "facil", "GLOBAL"));
        rutas.add(new Ruta("Barcelona", "ruta", 19, "dificil", "GLOBAL"));// esta es del tour de francia sprint
    }

    // =====================================================================
    // HELPERS DE BÚSQUEDA
    // =====================================================================

    private Usuario buscarUsuarioPorNombre(String nombre) {
        for (Usuario u : usuarios) {
            if (u.getNombre().equalsIgnoreCase(nombre))
                return u;
        }
        return null;
    }

    private Ruta buscarRutaPorNombre(String nombre) {
        for (Ruta r : rutas) {
            if (r.getNombre().equalsIgnoreCase(nombre))
                return r;
        }
        return null;
    }

    private int contarActividades(String nombreUsuario) {
        int cnt = 0;
        for (Actividad a : actividades) {
            if (a.getNombreUsuario().equalsIgnoreCase(nombreUsuario))
                cnt++;
        }
        return cnt;
    }

    private String leerTipoCiclismo() {
        System.out.println("  1.Ruta  2.MTB  3.Gravel  4.Urbano");
        int opc = leerEntero("  Tipo: ");
        switch (opc) {
            case 1:
                return "ruta";
            case 2:
                return "mtb";
            case 3:
                return "gravel";
            case 4:
                return "urbano";
            default:
                return "ruta";
        }
    }

    private String leerTipoTerreno() {
        System.out.println("  Tipo de terreno: 1.Ruta  2.MTB  3.Gravel  4.Urbano");
        int opc = leerEntero("  Tipo: ");
        switch (opc) {
            case 1:
                return "ruta";
            case 2:
                return "mtb";
            case 3:
                return "gravel";
            case 4:
                return "urbano";
            default:
                return "ruta";
        }
    }

    private String leerDificultad() {
        System.out.println("  Dificultad: 1.Facil  2.Medio  3.Dificil");
        int opc = leerEntero("  Dificultad: ");
        switch (opc) {
            case 1:
                return "facil";
            case 2:
                return "medio";
            case 3:
                return "dificil";
            default:
                return "medio";
        }
    }

    private String leerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int leerEntero(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Ingrese un numero entero.");
            }
        }
    }

    private double leerDecimal(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("  Ingrese un numero valido (ej: 12.5).");
            }
        }
    }
}