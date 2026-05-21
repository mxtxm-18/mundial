package main;

public class seleccion {

    private String nombre;
    private String pais;
    private String entrenador;

    public seleccion(String nombre, String pais, String entrenador) {
        this.nombre = nombre;
        this.pais = pais;
        this.entrenador = entrenador;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
    }

    public String getEntrenador() {
        return entrenador;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public void setEntrenador(String entrenador) {
        this.entrenador = entrenador;
    }

    @Override
    public String toString() {
        return "Seleccion: \n" + nombre +
               ",\n Pais: " + pais +
               ",\n Entrenador: " + entrenador;
    }
}
