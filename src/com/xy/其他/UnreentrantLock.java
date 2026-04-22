import java.util.concurrent.atomic.AtomicReference;

public class UnreentrantLock {
    private AtomicReference<Thread> owner = new AtomicReference<>();

    public void lock(){
        Thread thread = Thread.currentThread();
        for (;;){
            if (!owner.compareAndSet(null,thread)){
                return;
            }
        }
    }

    public void unlock(){
        Thread thread = Thread.currentThread();
        owner.compareAndSet(thread,null);
    }

    public static void main(String[] args) {

    }
}








































