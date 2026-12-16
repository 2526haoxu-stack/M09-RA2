public class Filosof extends Thread {
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;

    public Filosof(String nom) {
        super(nom);
        gana = 0;
    }

    public Forquilla getForquillaDreta() { return forquillaDreta; }
    public Forquilla getForquillaEsquerra() { return forquillaEsquerra; }

    public void setForquillaDreta(Forquilla forquillaDreta) { this.forquillaDreta = forquillaDreta; }
    public void setForquillaEsquerra(Forquilla forquillaEsquerra) { this.forquillaEsquerra = forquillaEsquerra; }

    public int getGana() { return gana; }
    public void setGana(int gana) { this.gana = gana; }

    public void menjar() throws InterruptedException {
        System.out.printf("Filòsof: %s menja%n", this.getName());
        Thread.sleep((int)(Math.random()*1000 + 1000));
        System.out.printf("Filòsof: %s ha acabat de menjar%n", this.getName());
    }

    public void pensar() throws InterruptedException {
        System.out.printf("Filòsof: %s pensant%n", this.getName());
        Thread.sleep((int)(Math.random()*1000 + 1000));
    }

    @Override
    public void run() {
        try {
            while (true) {
                boolean haMenjat = false;
                while (!haMenjat) {
                    if (!getForquillaEsquerra().getEnUs()) {
                        forquillaEsquerra.setEnUs(true);
                        System.out.printf("Filòsof: %s agafa la forquilla esquerra %d%n",this.getName(), forquillaEsquerra.getNumero());

                        if (!getForquillaDreta().getEnUs()) {
                            forquillaDreta.setEnUs(true);
                            System.out.printf("Filòsof: %s agafa la forquilla dreta %d%n",this.getName(), forquillaDreta.getNumero());
                            menjar();
                            forquillaEsquerra.setEnUs(false);
                            forquillaDreta.setEnUs(false);
                            haMenjat = true;
                        } else {
                            forquillaEsquerra.setEnUs(false);
                            System.out.printf("Filòsof: %s deixa l'esquerra(%d) i espera (dreta ocupada)%n",this.getName(), forquillaEsquerra.getNumero());
                        }
                    }

                    if (!haMenjat) {
                        gana++;
                        System.out.printf("Filòsof: %s gana=%d%n", this.getName(), gana);
                        Thread.sleep((int) (Math.random()*500 + 500));
                    }
                }

                pensar();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}