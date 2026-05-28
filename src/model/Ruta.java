package model;

/**
 * Representa una ruta ciclista en Rodando.
 * Puede ser una ruta predefinida de Medellín o creada por un usuario.
 */
public class Ruta {

    // ===== ATRIBUTOS =====
    private String nombre;
    private String tipo; // ruta | mtb | gravel | urbano
    private double distancia; // en kilómetros
    private String dificultad; // facil | medio | dificil
    private String propietario; // nombre del usuario que la creó ("GLOBAL" si es de Medellín)

    // ===== CONSTRUCTOR =====
    public Ruta(String nombre, String tipo, double distancia, String dificultad, String propietario) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.distancia = distancia;
        this.dificultad = dificultad;
        this.propietario = propietario;
    }

    // ===== GETTERS =====
    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public double getDistancia() {
        return distancia;
    }

    public String getDificultad() {
        return dificultad;
    }

    public String getPropietario() {
        return propietario;
    }

    /** Retorna true si la ruta es del catálogo global de Medellín. */
    public boolean esGlobal() {
        return propietario.equals("GLOBAL");
    }

    @Override
    public String toString() {
        String origen = esGlobal() ? "Medellín" : propietario;
        return String.format("%-28s | %-7s | %5.1f km | %-8s | %s",
                nombre, tipo, distancia, dificultad, origen);
    }
}