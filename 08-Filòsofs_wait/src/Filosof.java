
public class Filosof extends Thread {
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private int numeroComensal;
 
    public Filosof(int numeroComensal) {
        super("Fil" + numeroComensal);
        this.numeroComensal = numeroComensal;
        this.gana = 0;
    }
 
    public Forquilla getForquillaDreta() { return forquillaDreta; }
    public Forquilla getForquillaEsquerra() { return forquillaEsquerra; }
 
    public void setForquillaDreta(Forquilla forquillaDreta) { this.forquillaDreta = forquillaDreta; }
    public void setForquillaEsquerra(Forquilla forquillaEsquerra) { this.forquillaEsquerra = forquillaEsquerra; }
 
    public int getGana() { return gana; }
    public void setGana(int gana) { this.gana = gana; }
 
    public void menjar() throws InterruptedException {
        System.out.printf("%s menja%n", getName());
        Thread.sleep((int) (Math.random() * 1000 + 1000));   // 1s - 2s
        System.out.printf("%s ha acabat de menjar%n", getName());
    }
 
    // Espera (wait) fins que la forquilla esquerra estigui lliure i l'agafa
    public void agafarForquillaEsquerra() throws InterruptedException {
        System.out.printf("%s intenta agafar forquilla esquerra%n", getName());
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.printf("%s espera forquilla esq en mans de:%d%n",
                        getName(), forquillaEsquerra.getPropietari());
                forquillaEsquerra.wait();
            }
            forquillaEsquerra.setPropietari(numeroComensal);
        }
    }
 
    // No espera: retorna true si l'ha pogut agafar, false si estava ocupada
    public boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(numeroComensal);
                return true;
            }
            return false;
        }
    }
 
    // Allibera les forquilles que té aquest filòsof i desperta els que esperen
    public void dixarForquilles() {
        synchronized (forquillaEsquerra) {
            if (forquillaEsquerra.getPropietari() == numeroComensal) {
                forquillaEsquerra.setPropietari(Forquilla.LLIURE);
                forquillaEsquerra.notifyAll();
            }
        }
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == numeroComensal) {
                forquillaDreta.setPropietari(Forquilla.LLIURE);
                forquillaDreta.notifyAll();
            }
        }
    }
 
    public void pensar() throws InterruptedException {
        System.out.printf("%s pensant%n", getName());
        Thread.sleep((int) (Math.random() * 1000 + 1000));   // 1s - 2s
    }
 
    @Override
    public void run() {
        try {
            while (true) {
                agafarForquillaEsquerra();
                if (agafarForquillaDreta()) {
                    System.out.printf("%s té forquilles esq(%d) dreta(%d) i gana:%d%n",
                            getName(), forquillaEsquerra.getNumero(),
                            forquillaDreta.getNumero(), gana);
                    menjar();
                    dixarForquilles();
                    gana = 0;
                    pensar();
                } else {
                    // Li falta la dreta: deixa l'esquerra (evita bloqueig), espera 0,5s-1s i reintenta
                    gana++;
                    dixarForquilles();
                    Thread.sleep((int) (Math.random() * 500 + 500));
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}