package ListasGenericas.tp01.ejercicio2.estructuras.ejercicio2;

public class Estudiante {
    private String apellido;
    private String nombre;
    private String legajo;

    public Estudiante(String apellido, String nombre, String legajo){
        this.apellido= apellido;
        this.nombre=nombre;
        this.legajo=legajo;
    }
    public String tusDatos(){
        return "Apellido: "+ apellido + ", Nombre: " + nombre + ", Legajo: " + legajo;
    }
}
