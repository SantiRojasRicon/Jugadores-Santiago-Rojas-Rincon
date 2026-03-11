import java.util.Scanner;

public class Jugadores {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite codigo de jugador ");
        int id = sc.nextInt();

        Jugador jugador = new Jugador();
        if (id == 1) {
            jugador.name = "Lionel Messi";
            jugador.dorsal = 10;
            jugador.altura = 170;
            jugador.equipo = "Inter Miami";

            System.out.println("Jugador: " + jugador.name + ", Dorsal: " + jugador.dorsal +
                    ", Altura: " + jugador.altura + " cm, Equipo: " + jugador.equipo);
        } else if (id == 2) {
            jugador.name = "Cristiano Ronaldo";
            jugador.dorsal = 7;
            jugador.altura = 187;
            jugador.equipo = "Al Nassr";

            System.out.println("Jugador: " + jugador.name + ", Dorsal: " + jugador.dorsal +
                    ", Altura: " + jugador.altura + " cm, Equipo: " + jugador.equipo);
        } else if (id == 3) {
            jugador.name = "Kylian Mbappe";
            jugador.dorsal = 9;
            jugador.altura = 178;
            jugador.equipo = "Real Madrid";

            System.out.println("Jugador: " + jugador.name + ", Dorsal: " + jugador.dorsal +
                    ", Altura: " + jugador.altura + " cm, Equipo: " + jugador.equipo);
        } else {
            System.out.println("Jugador no existe");
        }

        sc.close();
    }
}