package parqueTematico;

import java.util.*;
import java.util.stream.Collectors;

public class ParqueTematico {
    private List<Atraccion> atracciones;
    private List<RegistroVisita> registros;

    public ParqueTematico() {
        atracciones = new ArrayList<>();
        registros = new ArrayList<>();
    }

    public void addAtraccion(Atraccion a) {
        atracciones.add(a);
    }

    public void addRegistro(RegistroVisita r) {
        registros.add(r);
    }

    // LISTAR atracciones ordenadas por duración ascendente
    public void listar() {
        atracciones.stream()
                .sorted(Comparator.comparingInt(Atraccion::getDuracion))
                .forEach(a -> {
                    System.out.println(a.getNombre() + " " + a.getCapacidad() + " " + a.getDuracion());
                });
    }
    public void consultar(String nombreAtraccion) {
        Optional<Atraccion> atr = atracciones.stream()
                .filter(a -> a.getNombre().equals(nombreAtraccion))
                .findFirst();
        if (atr.isPresent()) {
            Atraccion a = atr.get();
            int sum = registros.stream()
                    .filter(r -> r.getNombreAtraccion().equals(nombreAtraccion))
                    .mapToInt(RegistroVisita::getTiempoEspera)
                    .sum();
            long count = registros.stream()
                    .filter(r -> r.getNombreAtraccion().equals(nombreAtraccion))
                    .count();
            int promedio = count == 0 ? 0 : (int) Math.round(sum * 1.0 / count);

            System.out.println("Datos de la atracción '" + a.getNombre() + "':");
            System.out.println("Capacidad: " + a.getCapacidad());
            System.out.println("Duración: " + a.getDuracion());
            System.out.println("Promedio de espera: " + promedio);
        } else {
            System.out.println("Atraccion no encontrada");
        }
    }


    public void simular() {
        for (Atraccion a : atracciones) {
            String nombre = a.getNombre();
            Thread thread = new Thread(() -> {
                for (int i = 0; i < 3; i++) {
                    System.out.println(nombre + " ABIERTA");
                    System.out.println(nombre + " CERRADA");
                }
            });
            thread.start();
            try {
                thread.join();
            } catch (InterruptedException e) {
                // Manejo de error
                e.printStackTrace();
            }
        }
    }
}