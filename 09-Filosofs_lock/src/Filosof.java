
import java.util.concurrent.locks.ReentrantLock;
 
public class Filosof extends Thread {
    // Torn compartit: només un filòsof alhora pot estar agafant forquilles.
    // Evita que tots agafin l'esquerra i es quedin esperant la dreta (deadlock).
    private static final ReentrantLock torn = new ReentrantLock(true);
 
    private long iniciGana;
    private long fiGana;
    private long gana;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
 
    public Filosof(String nom) {
        super(nom);
    }
 
    public Forquilla getForquillaDreta() { return forquillaDreta; }
    public Forquilla getForquillaEsquerra() { return forquillaEsquerra; }
 
    public void setForquillaDreta(Forquilla forquillaDreta) { this.forquillaDreta = forquillaDreta; }
    public void setForquillaEsquerra(Forquilla forquillaEsquerra) { this.forquillaEsquerra = forquillaEsquerra; }
 
    public void menjar() throws InterruptedException {
        agafarForquilles();
        try {
            System.out.printf("%s menja amb gana %d%n", getName(), calcularGana());
            Thread.sleep((long) (Math.random() * 1000 + 1000));   // 1s - 2s
            System.out.printf("%s ha acabat de menjar%n", getName());
            resetGana();
        } finally {
            dixarForquilles();
        }
    }
 
    public void agafarForquilles() {
        torn.lock();
        try {
            agafarForquillaEsquerra();
            agafarForquillaDreta();
        } finally {
            torn.unlock();
        }
        System.out.printf("%s té forquilles esq(%d) dreta(%d)%n",
                getName(), forquillaEsquerra.getNum(), forquillaDreta.getNum());
    }
 
    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }
 
    public void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }
 
    public void dixarForquilles() {
        System.out.printf("%s deixa les forquilles%n", getName());
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
    }
 
    public void pensar() throws InterruptedException {
        iniciGana = System.currentTimeMillis();
        System.out.printf("%s pensant%n", getName());
        Thread.sleep((long) (Math.random() * 1000 + 1000));   // 1s - 2s
    }
 
    public long calcularGana() {
        fiGana = System.currentTimeMillis();
        gana = (fiGana - iniciGana) / 1000;   // en segons
        return gana;
    }
 
    public void resetGana() {
        iniciGana = System.currentTimeMillis();
        gana = 0;
    }
 
    @Override
    public void run() {
        resetGana();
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