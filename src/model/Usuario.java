package model;

import java.util.ArrayList;

/**
 * Representa un ciclista registrado en Rodando.
 * Contiene su perfil, estadísticas, amigos y rutas favoritas.
 */
public class Usuario {

    // ===== ATRIBUTOS =====
    private String nombre;
    private String contrasena;
    private int edad;
    private String ciudad;
    private ArrayList<String> tipos; // tipos de ciclismo que practica
    private ArrayList<String> amigos; // nombres de amigos conectados
    private ArrayList<String> rutasFavoritas; // nombres de rutas asociadas

    // estadísticas
    private double kmTotales;
    private double tiempoTotalHoras;
    private double ftp;

    // ===== CONSTRUCTOR =====
    public Usuario(String nombre, String contrasena, int edad, String ciudad) {
        this.nombre = nombre;
        this.contrasena = contrasena;
        this.edad = edad;
        this.ciudad = ciudad;
        this.tipos = new ArrayList<>();
        this.amigos = new ArrayList<>();
        this.rutasFavoritas = new ArrayList<>();
        this.kmTotales = 0;
        this.tiempoTotalHoras = 0;
        this.ftp = 0;
    }

    // ===== GETTERS Y SETTERS =====
    public String getNombre() {
        return nombre;
    }

    public String getContrasena() {
        return contrasena;
    }

    public int getEdad() {
        return edad;
    }

    public String getCiudad() {
        return ciudad;
    }

    public ArrayList<String> getTipos() {
        return tipos;
    }

    public ArrayList<String> getAmigos() {
        return amigos;
    }

    public ArrayList<String> getRutasFavoritas() {
        return rutasFavoritas;
    }

    public double getKmTotales() {
        return kmTotales;
    }

    public void setKmTotales(double km) {
        this.kmTotales = km;
    }

    public double getTiempoTotalHoras() {
        return tiempoTotalHoras;
    }

    public void setTiempoTotalHoras(double t) {
        this.tiempoTotalHoras = t;
    }

    public double getFtp() {
        return ftp;
    }

    public void setFtp(double ftp) {
        this.ftp = ftp;
    }

    // ===== MÉTODOS =====

    /** Agrega un tipo de ciclismo si no está ya en la lista. */
    public void agregarTipo(String tipo) {
        if (!tipos.contains(tipo))
            tipos.add(tipo);
    }

    /** Conecta un amigo si no está ya en la lista. */
    public void agregarAmigo(String nombreAmigo) {
        if (!amigos.contains(nombreAmigo))
            amigos.add(nombreAmigo);
    }

    /** Asocia una ruta favorita si no está ya en la lista. */
    public void agregarRuta(String nombreRuta) {
        if (!rutasFavoritas.contains(nombreRuta))
            rutasFavoritas.add(nombreRuta);
    }

    /** Calcula la velocidad promedio en km/h. */
    public double getVelocidadPromedio() {
        if (tiempoTotalHoras == 0)
            return 0;
        return kmTotales / tiempoTotalHoras;
    }

    @Override
    public String toString() {
        String tiposStr = tipos.isEmpty() ? "Sin tipo" : String.join(", ", tipos);
        return String.format("%-18s | %-15s | Edad: %2d | KM: %6.1f | FTP: %3.0fw | %s",
                nombre, ciudad, edad, kmTotales, ftp, tiposStr);
    }
}