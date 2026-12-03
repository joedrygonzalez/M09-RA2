public class Administracio {
    private final int num_poblacio_activa = 50;
    private final Treballador[] poblacio_activa = new Treballador[num_poblacio_activa];

    public Administracio() {
        for (int i = 0; i < num_poblacio_activa; i++) {
            poblacio_activa[i] = new Treballador("Ciutadà-" + i, 25000, 20, 65);
        }
    }

    public void simula() {
        for (Treballador t : poblacio_activa) {
            t.start();
        }

        for (Treballador t : poblacio_activa) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            System.out.printf("%s -> edat: %d / total: %.2f%n",
                    t.getName(), t.getEdat(), t.getCobrat());
        }
    }

    public static void main(String[] args) {
        new Administracio().simula();
    }
}
