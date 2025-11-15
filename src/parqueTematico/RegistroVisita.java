package parqueTematico;

public class RegistroVisita {
    private String nombreVisitante;
    private String nombreAtraccion;
    private int tiempoEspera;

    public RegistroVisita(String nombreVisitante, String nombreAtraccion, int tiempoEspera) {
        this.nombreVisitante = nombreVisitante;
        this.nombreAtraccion = nombreAtraccion;
        this.tiempoEspera = tiempoEspera;
    }

    public String getNombreAtraccion() {
        return nombreAtraccion;
    }

    public int getTiempoEspera() {
        return tiempoEspera;
    }
}




