package model;

/**
 * Representa una actividad completada por un ciclista en una ruta.
 * Se usa para el leaderboard y para actualizar estadísticas del usuario.
 */
public class Actividad {

    // ===== ATRIBUTOS =====
    private String nombreUsuario;
    private String nombreRuta;
    private double tiempoMinutos;
    private double distanciaKm;
    private String fecha;

    // ===== CONSTRUCTOR =====
    public Actividad(String nombreUsuario, String nombreRuta,
            double tiempoMinutos, double distanciaKm, String fecha) {
        this.nombreUsuario = nombreUsuario;
        this.nombreRuta = nombreRuta;
        this.tiempoMinutos = tiempoMinutos;
        this.distanciaKm = distanciaKm;
        this.fecha = fecha;
    }

    // ===== GETTERS =====
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getNombreRuta() {
        return nombreRuta;
    }

    public double getTiempoMinutos() {
        return tiempoMinutos;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public String getFecha() {
        return fecha;
    }

    /** Calcula la velocidad de esta actividad en km/h. */
    public double getVelocidad() {
        if (tiempoMinutos == 0)
            return 0;
        return (distanciaKm / tiempoMinutos) * 60;
    }

    @Override
    public String toString() {
        int horas = (int) (tiempoMinutos / 60);
        int mins = (int) (tiempoMinutos % 60);
        return String.format("%-18s | %02d:%02d | %5.1f km | %4.1f km/h | %s",
                nombreUsuario, horas, mins, distanciaKm, getVelocidad(), fecha);
    }
}