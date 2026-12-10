import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {
    private List<Assistent> list;
    private int placesDisponibles;

    public Esdeveniment(int plazas) {
        list = new ArrayList<>();
        placesDisponibles = plazas;
    }

    public synchronized void ferReserva(Assistent a) throws InterruptedException {
        while(placesDisponibles == 0) {
            wait();
        }
        list.add(a);
        placesDisponibles--;
        System.out.println(a.getName() + " ha fet una reserva. Places disponibles: " + placesDisponibles);
    }

    public synchronized void cancelaReserva(Assistent a) {
        if (list.remove(a)) {
            placesDisponibles++;
            System.out.println(a.getName() + " ha cancel·lar una reserva. Places disponibles: " + placesDisponibles);
            notifyAll();
        } else System.out.println(a.getName() + " no ha pogut cancel·lat una reserva inexistent. Places disponibles: " + placesDisponibles);
    }
}