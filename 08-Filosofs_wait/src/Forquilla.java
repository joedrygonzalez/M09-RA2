public class Forquilla {
    public static final int LLIURE = -1;

    private final int numero;
    private int propietari = LLIURE;

    public Forquilla(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public int getPropietari() {
        return propietari;
    }

    public void setPropietari(int propietari) {
        this.propietari = propietari;
    }
}