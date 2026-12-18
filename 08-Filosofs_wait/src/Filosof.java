import java.util.Random;

public class Filosof extends Thread {
   private static final Object LOCK = new Object();

    private final int numero;
    private final Random rnd = new Random();
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana = 0;

    public Filosof(int numero) {
        super("Fil" + numero);
        this.numero = numero;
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

    private boolean agafarForquilles() {
        System.out.println(getName() + " intenta agafar forquilla esquerra");
        synchronized (LOCK) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE
                    || forquillaDreta.getPropietari() != Forquilla.LLIURE) {
                if (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                    System.out.println(getName() + " espera forquilla esq en mans de:"
                            + forquillaEsquerra.getPropietari());
                } else {
                    System.out.println(getName() + " espera forquilla dreta en mans de:"
                            + forquillaDreta.getPropietari());
                }
                gana++;
                try {
                    LOCK.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return false;
                }
            }
            agafarForquillaEsquerra();
            agafarForquillaDreta();
            System.out.println(getName() + " té forquilles esq("
                    + forquillaEsquerra.getNumero() + ") dreta("
                    + forquillaDreta.getNumero() + ") i gana:" + gana);
        }
        return true;
    }

    private void agafarForquillaEsquerra() {
        forquillaEsquerra.setPropietari(numero);
    }

    private void agafarForquillaDreta() {
        forquillaDreta.setPropietari(numero);
    }

    private void dixarForquilles() {
        synchronized (LOCK) {
            forquillaEsquerra.setPropietari(Forquilla.LLIURE);
            forquillaDreta.setPropietari(Forquilla.LLIURE);
            LOCK.notifyAll();
        }
    }

    private void menjar() throws InterruptedException {
        if (!agafarForquilles()) {
            throw new InterruptedException();
        }
        System.out.println(getName() + " menja");
        Thread.sleep(1000 + rnd.nextInt(1001));
        System.out.println(getName() + " ha acabat de menjar");
        dixarForquilles();
    }

    private void pensar() throws InterruptedException {
        System.out.println(getName() + " pensant");
        Thread.sleep(1000 + rnd.nextInt(1001));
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