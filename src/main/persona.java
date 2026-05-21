package main;

public class persona {
    private String nombre;
    private int edad;
    private int dpi;
    private String telefono;

    public persona(String nombre, int edad, int dpi, String telefono) {
        this.nombre = nombre;
        this.edad = edad;
        this.dpi = dpi;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public int getDpi() {
        return dpi;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setDpi(int dpi) {
        this.dpi = dpi;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "persona{" 
                + "\nnombre: " + nombre + "\n"+
                "\n edad: " + edad +"\n"+
                " \ndpi: " + dpi + "\n"+
                " \ntelefono: " + telefono + '}';
    }


    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
