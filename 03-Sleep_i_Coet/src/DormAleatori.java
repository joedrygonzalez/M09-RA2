public class DormAleatori extends Thread {
    private final long inici;

    public DormAleatori(String nom) {
        super(nom);
        inici = System.currentTimeMillis();
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            int interval = (int)(Math.random() * 1000);
            long tempsTotal = System.currentTimeMillis() - inici;
            System.out.printf("%-4s(%s) a dormit %3dms total %4dms%n", getName(),i,interval,tempsTotal); 
            try {
                Thread.sleep(interval);    
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
    public static void main(String[] args) {
        DormAleatori joan = new DormAleatori("Joan");
        DormAleatori pep = new DormAleatori("Pep");

        System.out.println("-- Fi -----------");
        joan.start();
        pep.start();
    }   
}
