public class Compte {
    private static final Compte INSTANCIA = new Compte();

    private float saldo;

    private Compte() {
        this.saldo = 0f;
    }

    public static Compte getInstancia() {
        return INSTANCIA;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }
}