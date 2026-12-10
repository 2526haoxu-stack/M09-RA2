public class Organitzador {
    public static void main(String[] args) {
        Esdeveniment es = new Esdeveniment(5);
        Assistent[] array = new Assistent[10];

        for (int i = 0; i < array.length; i++) {
            array[i] = new Assistent(i, es);
        }

        for (Assistent a : array) {
            a.start();
        }
    }
}