import java.util.Random;

public class Soci extends Thread {
    private final Compte compte;
    private final float aportacio = 10f;
    private final int esperaMax = 100;
    private final Random rnd = new Random();
    private final int maxAnys = 10;

    public Soci() {
        compte = Compte.getCompte();
    }

    public void run() {
        for (int i = 0; i < maxAnys*12; i++) {
            synchronized (compte) {
                float saldo = compte.getSaldo();
                compte.setSaldo((i%2==0) ? saldo+aportacio : saldo-aportacio);
            }

            try {
                int interval = rnd.nextInt(esperaMax);
                Thread.sleep(interval);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public Compte getCompte() { return compte; }
}