package util;

import model.Actividad;
import model.Ruta;
import model.Usuario;

import java.io.*;
import java.util.ArrayList;

/**
 * Gestiona la lectura y escritura de datos en archivos CSV.
 * Los archivos se guardan en la carpeta data/ del proyecto.
 *
 * Archivos:
 * usuarios.csv → perfiles de usuarios
 * rutas.csv → catálogo de rutas
 * actividades.csv → actividades registradas
 * amigos.csv → conexiones de amistad
 * rutas_usuario.csv → rutas favoritas por usuario
 */
public class Persistencia {

    private static final String DIR = "data/";
    private static final String USUARIOS = DIR + "usuarios.csv";
    private static final String RUTAS = DIR + "rutas.csv";
    private static final String ACTIV = DIR + "actividades.csv";
    private static final String AMIGOS = DIR + "amigos.csv";
    private static final String RUT_USR = DIR + "rutas_usuario.csv";
    private static final String TIPOS_USR = DIR + "tipos_usuario.csv";

    // =====================================================================
    // INICIALIZAR
    // =====================================================================

    /** Crea la carpeta data/ si no existe. */
    public static void inicializarDirectorio() {
        File dir = new File(DIR);
        if (!dir.exists())
            dir.mkdirs();
    }

    // =====================================================================
    // GUARDAR
    // =====================================================================

    /** Guarda todos los datos en disco. */
    public static void guardarTodo(ArrayList<Usuario> usuarios,
            ArrayList<Ruta> rutas,
            ArrayList<Actividad> actividades) {
        inicializarDirectorio();
        guardarUsuarios(usuarios);
        guardarRutas(rutas);
        guardarActividades(actividades);
        guardarAmigos(usuarios);
        guardarRutasUsuario(usuarios);
        guardarTiposUsuario(usuarios);
    }

    private static void guardarUsuarios(ArrayList<Usuario> usuarios) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(USUARIOS))) {
            pw.println("nombre,contrasena,edad,ciudad,km,tiempo,ftp");
            for (Usuario u : usuarios) {
                pw.printf("%s,%s,%d,%s,%.2f,%.2f,%.2f%n",
                        limpiar(u.getNombre()), limpiar(u.getContrasena()),
                        u.getEdad(), limpiar(u.getCiudad()),
                        u.getKmTotales(), u.getTiempoTotalHoras(), u.getFtp());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar usuarios: " + e.getMessage());
        }
    }

    private static void guardarRutas(ArrayList<Ruta> rutas) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(RUTAS))) {
            pw.println("nombre,tipo,distancia,dificultad,propietario");
            for (Ruta r : rutas) {
                pw.printf("%s,%s,%.2f,%s,%s%n",
                        limpiar(r.getNombre()), r.getTipo(),
                        r.getDistancia(), r.getDificultad(),
                        limpiar(r.getPropietario()));
            }
        } catch (IOException e) {
            System.out.println("Error al guardar rutas: " + e.getMessage());
        }
    }

    private static void guardarActividades(ArrayList<Actividad> actividades) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ACTIV))) {
            pw.println("usuario,ruta,tiempo,distancia,fecha");
            for (Actividad a : actividades) {
                pw.printf("%s,%s,%.2f,%.2f,%s%n",
                        limpiar(a.getNombreUsuario()), limpiar(a.getNombreRuta()),
                        a.getTiempoMinutos(), a.getDistanciaKm(), a.getFecha());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar actividades: " + e.getMessage());
        }
    }

    private static void guardarAmigos(ArrayList<Usuario> usuarios) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(AMIGOS))) {
            pw.println("usuario,amigo");
            for (Usuario u : usuarios) {
                for (String amigo : u.getAmigos()) {
                    pw.printf("%s,%s%n", limpiar(u.getNombre()), limpiar(amigo));
                }
            }
        } catch (IOException e) {
            System.out.println("Error al guardar amigos: " + e.getMessage());
        }
    }

    private static void guardarRutasUsuario(ArrayList<Usuario> usuarios) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(RUT_USR))) {
            pw.println("usuario,ruta");
            for (Usuario u : usuarios) {
                for (String ruta : u.getRutasFavoritas()) {
                    pw.printf("%s,%s%n", limpiar(u.getNombre()), limpiar(ruta));
                }
            }
        } catch (IOException e) {
            System.out.println("Error al guardar rutas de usuario: " + e.getMessage());
        }
    }

    private static void guardarTiposUsuario(ArrayList<Usuario> usuarios) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(TIPOS_USR))) {
            pw.println("usuario,tipo");
            for (Usuario u : usuarios) {
                for (String tipo : u.getTipos()) {
                    pw.printf("%s,%s%n", limpiar(u.getNombre()), tipo);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al guardar tipos: " + e.getMessage());
        }
    }

    // =====================================================================
    // CARGAR
    // =====================================================================

    /**
     * Carga todos los datos desde disco.
     * Retorna Object[] con { usuarios, rutas, actividades }
     */
    public static Object[] cargarTodo() {
        ArrayList<Usuario> usuarios = cargarUsuarios();
        ArrayList<Ruta> rutas = cargarRutas();
        ArrayList<Actividad> actividades = cargarActividades();
        cargarAmigos(usuarios);
        cargarRutasUsuario(usuarios);
        cargarTiposUsuario(usuarios);
        return new Object[] { usuarios, rutas, actividades };
    }

    private static ArrayList<Usuario> cargarUsuarios() {
        ArrayList<Usuario> lista = new ArrayList<>();
        File archivo = new File(USUARIOS);
        if (!archivo.exists())
            return lista;
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            br.readLine(); // saltar cabecera
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty())
                    continue;
                String[] p = linea.split(",");
                if (p.length >= 7) {
                    Usuario u = new Usuario(p[0], p[1], Integer.parseInt(p[2]), p[3]);
                    u.setKmTotales(Double.parseDouble(p[4]));
                    u.setTiempoTotalHoras(Double.parseDouble(p[5]));
                    u.setFtp(Double.parseDouble(p[6]));
                    lista.add(u);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar usuarios: " + e.getMessage());
        }
        return lista;
    }

    private static ArrayList<Ruta> cargarRutas() {
        ArrayList<Ruta> lista = new ArrayList<>();
        File archivo = new File(RUTAS);
        if (!archivo.exists())
            return lista;
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            br.readLine();
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty())
                    continue;
                String[] p = linea.split(",");
                if (p.length >= 5) {
                    lista.add(new Ruta(p[0], p[1], Double.parseDouble(p[2]), p[3], p[4]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar rutas: " + e.getMessage());
        }
        return lista;
    }

    private static ArrayList<Actividad> cargarActividades() {
        ArrayList<Actividad> lista = new ArrayList<>();
        File archivo = new File(ACTIV);
        if (!archivo.exists())
            return lista;
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            br.readLine();
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty())
                    continue;
                String[] p = linea.split(",");
                if (p.length >= 5) {
                    lista.add(new Actividad(p[0], p[1],
                            Double.parseDouble(p[2]),
                            Double.parseDouble(p[3]), p[4]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar actividades: " + e.getMessage());
        }
        return lista;
    }

    private static void cargarAmigos(ArrayList<Usuario> usuarios) {
        File archivo = new File(AMIGOS);
        if (!archivo.exists())
            return;
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            br.readLine();
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty())
                    continue;
                String[] p = linea.split(",");
                if (p.length >= 2) {
                    for (Usuario u : usuarios) {
                        if (u.getNombre().equals(p[0])) {
                            u.agregarAmigo(p[1]);
                            break;
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar amigos: " + e.getMessage());
        }
    }

    private static void cargarRutasUsuario(ArrayList<Usuario> usuarios) {
        File archivo = new File(RUT_USR);
        if (!archivo.exists())
            return;
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            br.readLine();
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty())
                    continue;
                String[] p = linea.split(",");
                if (p.length >= 2) {
                    for (Usuario u : usuarios) {
                        if (u.getNombre().equals(p[0])) {
                            u.agregarRuta(p[1]);
                            break;
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar rutas de usuario: " + e.getMessage());
        }
    }

    private static void cargarTiposUsuario(ArrayList<Usuario> usuarios) {
        File archivo = new File(TIPOS_USR);
        if (!archivo.exists())
            return;
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            br.readLine();
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty())
                    continue;
                String[] p = linea.split(",");
                if (p.length >= 2) {
                    for (Usuario u : usuarios) {
                        if (u.getNombre().equals(p[0])) {
                            u.agregarTipo(p[1]);
                            break;
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar tipos: " + e.getMessage());
        }
    }

    // =====================================================================
    // HELPER
    // =====================================================================

    /** Reemplaza comas internas para no dañar el formato CSV. */
    private static String limpiar(String valor) {
        if (valor == null)
            return "";
        return valor.replace(",", ";");
    }
}