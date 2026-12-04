public class Associacio {
    int numSocio = 1000;
    Soci[] socis;

    public Associacio() {
        socis = new Soci[numSocio];
        for (int i = 0; i < socis.length; i++) { socis[i] = new Soci(); }
    }

    public void iniciaCompteTempsSocis() {
        for (Soci s : socis) { s.start(); }
    }

    public void esperaPeriodeSocis() {
        for (Soci s : socis) {
            try {
                s.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void mostraBalancCompte() {
        System.out.printf("Saldo: %.2f%n", socis[0].getCompte().getSaldo());
    }

    public static void main(String[] args) {
        Associacio a = new Associacio();
        a.iniciaCompteTempsSocis();
        a.esperaPeriodeSocis();
        a.mostraBalancCompte();
    }
}