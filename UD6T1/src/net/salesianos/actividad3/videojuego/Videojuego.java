package net.salesianos.actividad3.videojuego;

public class Videojuego {
    private String titulo;
    private String genero;
    private double horasJugadas;

    public Videojuego(String titulo, String genero, double horasJugadas) {
        this.titulo = titulo;
        this.genero = genero;
        this.horasJugadas = horasJugadas;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public double getHorasJugadas() { return horasJugadas; }
    public void setHorasJugadas(double horasJugadas) { this.horasJugadas = horasJugadas; }

    @Override
    public String toString() {
        return "Videojuego [titulo=" + titulo + ", genero=" + genero + ", horas=" + horasJugadas + "]";
    }
}