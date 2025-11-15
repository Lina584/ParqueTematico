
package parqueTematico;

public class Atraccion {
    private String nombre;
    private int capacidad;
    private int duracion;
    public Atraccion(String nombre, int capacidad, int duracion) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.duracion = duracion;
    }
    public String getNombre() { return nombre; }
    public int getCapacidad() { return capacidad; }
    public int getDuracion() { return duracion; }
}
