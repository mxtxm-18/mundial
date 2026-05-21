package main;



public class jugador extends persona{
    
    private int numcamisa ;
    private  String seleccion;
    private String pais;

    public jugador(int numcamisa, String seleccion, String pais, String nombre, int edad, int dpi, String telefono) {
        super(nombre, edad, dpi, telefono);
        this.numcamisa = numcamisa;
        this.seleccion = seleccion;
        this.pais = pais;
    }

    public int getNumcamisa() {
        return numcamisa;
    }

    public String getSeleccion() {
        return seleccion;
    }

    public String getPais() {
        return pais;
    }

    public void setNumcamisa(int numcamisa) {
        this.numcamisa = numcamisa;
    }

    public void setSeleccion(String seleccion) {
        this.seleccion = seleccion;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }
    
    public void crearjugador(){ 
    
    
    
    } 

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("jugador{");
        sb.append("numcamisa=").append(numcamisa);
        sb.append(", seleccion=").append(seleccion);
        sb.append(", pais=").append(pais);
        sb.append('}');
        return sb.toString();
    }


    
    
    
    
    
    
    
    
    
}
