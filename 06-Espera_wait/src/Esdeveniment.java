import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {
    private final List<Assistent> reserves = new ArrayList<>();
    private int placesDisponibles;

    public Esdeveniment(int placesMax) {
        this.placesDisponibles = placesMax;
    }

    public synchronized void ferReserva(Assistent a) {
        while (placesDisponibles == 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        reserves.add(a);
        placesDisponibles--;
        System.out.println(a.getName() + " ha fet una reserva. Places disponibles: "
                + placesDisponibles);
    }

    public synchronized void cancelaReserva(Assistent a) {
        if (reserves.remove(a)) {
            placesDisponibles++;
            System.out.println(a.getName() + " ha cancel·lat una reserva. Places disponibles: "
                    + placesDisponibles);
            notifyAll();
        } else {
            System.out.println(a.getName()
                    + " no ha pogut cancel·lar una reserva inexistent. Places disponibles: "
                    + placesDisponibles);
        }
    }
}