public class Forquilla {
    private final int numero;
    private boolean enUs = false;

    public Forquilla(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public synchronized boolean isEnUs() {
        return enUs;
    }

    public synchronized void setEnUs(boolean enUs) {
        this.enUs = enUs;
    }

    public synchronized boolean agafa() {
        if (enUs) {
            return false;
        }
        enUs = true;
        return true;
    }

    public synchronized void deixa() {
        enUs = false;
    }
}