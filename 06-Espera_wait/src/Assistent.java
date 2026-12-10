public class Assistent extends Thread {
    private final Esdeveniment es;
    final static float PROBABILITAT = 0.5f;

    public Assistent(int n, Esdeveniment es) {
        super("Assistent-" + n);
        this.es = es;
    }

    public void run() {
        try {
            while(true) {
                if (Math.random() > PROBABILITAT) es.ferReserva(this);
                else es.cancelaReserva(this);

                Thread.sleep((long) (Math.random() * 1000));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}