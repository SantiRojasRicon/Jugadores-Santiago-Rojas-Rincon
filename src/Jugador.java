import java.util.Date;
public class Jugador {

    String name;
    String equipo;
    int id;
    int dorsal;
    float peso;
    float altura;
    Date nacimiento;
    public boolean pasar(Jugador receptor, float fuerza) {
        System.out.println(name + " pasa el balón a " + receptor.name + " con fuerza " + fuerza);
        return true;
    }
    public void correr() {
        System.out.println(name + " está corriendo");
    }
    public boolean patear(float potencia, String direccion) {
        System.out.println(name + " patea con potencia " + potencia + " hacia " + direccion);
        return true;
    }
}