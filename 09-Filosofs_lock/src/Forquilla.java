import java.util.concurrent.locks.ReentrantLock;

public class Forquilla {
    private final int num;
    // true = Lock just: la forquilla es dona al fil que fa més que espera
    private final ReentrantLock bloqueig = new ReentrantLock(true);

    public Forquilla(int num) {
        this.num = num;
    }

    public int getNum() {
        return num;
    }

    public void agafar() {
        bloqueig.lock();
    }

    public void deixar() {
        bloqueig.unlock();
    }
}