package main;

public class mundial {

    private String nombre;
    private int anio;
    private String paisSede;

    public mundial(String nombre, int anio, String paisSede) {
        this.nombre = nombre;
        this.anio = anio;
        this.paisSede = paisSede;
    }

    public String getNombre() {
        return nombre;
    }

    public int getAnio() {
        return anio;
    }

    public String getPaisSede() {
        return paisSede;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public void setPaisSede(String paisSede) {
        this.paisSede = paisSede;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("mundial{");
        sb.append("nombre=").append(nombre);
        sb.append(", anio=").append(anio);
        sb.append(", paisSede=").append(paisSede);
        sb.append('}');
        return sb.toString();
    }


}
