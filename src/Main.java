package parqueTematico;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ParqueTematico parque = new ParqueTematico();
        int nAtracciones = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < nAtracciones; i++) {
            String[] parts = sc.nextLine().split(",");
            parque.addAtraccion(new Atraccion(parts[0], Integer.parseInt(parts[1]),
                    Integer.parseInt(parts[2])));
        }
        int nRegistros = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < nRegistros; i++) {
            String[] reg = sc.nextLine().split(",");
            parque.addRegistro(new RegistroVisita(reg[0], reg[1],
                    Integer.parseInt(reg[2])));
        }
        String comando;
        while (!(comando = sc.nextLine()).equals("FIN")) {
            if (comando.equals("LISTAR")) {
                parque.listar();
            } else if (comando.startsWith("CONSULTAR")) {
                String nombreAtraccion = comando.split(" ")[1];
                parque.consultar(nombreAtraccion);
            } else if (comando.equals("SIMULAR")) {
                parque.simular();
            }
        }
        sc.close();
    }
}