import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana = 0;
    private final Random rnd = new Random();

    public Filosof(String nom) {
        super(nom);
    }

    public void setForquillaEsquerra(Forquilla f) {
        this.forquillaEsquerra = f;
    }

    public void setForquillaDreta(Forquilla f) {
        this.forquillaDreta = f;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public int getGana() {
        return gana;
    }

    private boolean agafarForquillaEsquerra() {
        if (forquillaEsquerra.agafa()) {
            System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra "
                    + forquillaEsquerra.getNumero());
            return true;
        }
        return false;
    }

    private boolean agafarForquillaDreta() {
        if (forquillaDreta.agafa()) {
            System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta "
                    + forquillaDreta.getNumero());
            return true;
        }
        return false;
    }

    private boolean agafarForquilles() {
        if (!agafarForquillaEsquerra()) {
            return false;
        }
        if (!agafarForquillaDreta()) {
            forquillaEsquerra.deixa();
            System.out.println("Filòsof: " + getName() + " deixa l'esquerra("
                    + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
            return false;
        }
        return true;
    }

    private void dixarForquilles() {
        forquillaEsquerra.deixa();
        forquillaDreta.deixa();
    }

    private void menjar() throws InterruptedException {
        while (!agafarForquilles()) {
            gana++;
            System.out.println("Filòsof: " + getName() + " gana=" + gana);
            Thread.sleep(500 + rnd.nextInt(501));
        }
        System.out.println("Filòsof: " + getName() + " menja");
        Thread.sleep(1000 + rnd.nextInt(1001)); // entre 1 i 2 s
        dixarForquilles();
        System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
    }

    private void pensar() throws InterruptedException {
        System.out.println("Filòsof: " + getName() + " pensant");
        Thread.sleep(1000 + rnd.nextInt(1001)); // entre 1 i 2 s
    }

    @Override
    public void run() {
        try {
            while (true) {
                menjar();
                pensar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}