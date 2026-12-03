public class Motor extends Thread {
    private final int id;
    private int potenciaActual = 0;
    private int potenciaObjectiu = 0;
    
    private boolean pendent = false;

    public Motor(int id) {
        super("Motor " + id);
        this.id = id;
    }

    public synchronized void setPotencia(int p) {
        potenciaObjectiu = p;
        pendent = true;
        notifyAll();
    }

    @Override
    public void run() {
        try {
            synchronized (this) {
                while (!pendent) {
                    wait();
                }
            }

            while (true) {
                int objectiu;
                int actual;
                synchronized (this) {
                    pendent = false;
                    objectiu = potenciaObjectiu;
                    actual = potenciaActual;
                }

                if (actual == objectiu) {
                    System.out.println("Motor " + id + ": FerRes Objectiu: "
                            + objectiu + " Actual: " + actual);
                    if (objectiu == 0) {
                        return;
                    }
                    synchronized (this) {
                        while (!pendent) {
                            wait();
                        }
                    }
                    continue;
                }

                Thread.sleep(1000 + (long) (Math.random() * 1001));

                synchronized (this) {
                    if (potenciaActual < potenciaObjectiu) {
                        potenciaActual++;
                        System.out.println("Motor " + id + ": Incre. Objectiu: "
                                + potenciaObjectiu + " Actual: " + potenciaActual);
                    } else if (potenciaActual > potenciaObjectiu) {
                        potenciaActual--;
                        System.out.println("Motor " + id + ": Decre. Objectiu: "
                                + potenciaObjectiu + " Actual: " + potenciaActual);
                    }
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}