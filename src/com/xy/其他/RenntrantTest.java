public class RenntrantTest implements Runnable{

    public synchronized void get(){
        System.out.println(Thread.currentThread().getName());
        set();
    }

    public synchronized void set(){
        System.out.println(Thread.currentThread().getName());
    }

    @Override
    public void run() {
        get();
    }

    public static void main(String[] args) {
        RenntrantTest renntrantTest = new RenntrantTest();
        for (;;){
            new Thread(renntrantTest).start();
        }
    }
}
