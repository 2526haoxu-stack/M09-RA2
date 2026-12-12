public class Taula {
    private Filosof[] comensals;
    private Forquilla[] forquilles;

    public Taula(int numFilosofs) {
        comensals = new Filosof[numFilosofs];
        forquilles = new Forquilla[comensals.length];

        for (int i = 0; i < forquilles.length; i++) {
            forquilles[i] = new Forquilla(i);
        }

        for (int i = 0; i < comensals.length; i++) {
            comensals[i] = new Filosof("fil"+i);
        }

        for (int i = 0; i < numFilosofs; i++) {
            comensals[i].setForquillaEsquerra(forquilles[i]);
            comensals[i].setForquillaDreta(forquilles[(i+1)%numFilosofs]);
        }
    }

    public void showTaula() {
        for (int i = 0; i < comensals.length; i++) {
            System.out.printf("Comensal:%s esq:%d dret:%d%n", comensals[i].getName(), comensals[i].getForquillaEsquerra().getNumero(), comensals[i].getForquillaDreta().getNumero());
        }

        System.out.printf("--------------------------------------%n");
    }

    public void cridarATaula() {
        for (int i = 0; i < comensals.length; i++) {
            comensals[i].start();
        }
    }

    public static void main(String[] args) {
        Taula t = new Taula(4);
        t.showTaula();
        t.cridarATaula();
    }
}