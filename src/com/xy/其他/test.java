import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class test {
    public static void main(String[] args) throws ExecutionException, InterruptedException, InstantiationException, IllegalAccessException {
        System.out.println(new String("111") == new String("111"));
        int a = 1;
        int b = 2;
//        b = (a + b) - (a = b);
        int t = a;
        a = b;
        b = t;
        System.out.println(a);
        System.out.println(b);
        ArrayList<String> strings = new ArrayList<>();

        Future<String> submit = Executors.newSingleThreadExecutor().submit(new Callable<String>() {
            @Override
            public String call() throws Exception {
                String o = null;
                return o;
            }
        });
        String s = submit.get();

        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();

        Point<String, Integer> point = new Point<>();
        point.setVar("123");
        point.setNum(12);


    }

    ExecutorService executorService = Executors.newFixedThreadPool(3);
    public List<Object> get(List<String> list,final int threadNum) throws ExecutionException, InterruptedException {
        ArrayList<Future<List<String>>> futures = new ArrayList<>(3);
        Callable<List<String>> task1 = new Callable<List<String>>() {

            @Override
            public List<String> call() throws Exception {
                ArrayList<String> strings = new ArrayList<>();
                return strings;
            }
        };
        Callable<List<String>> task2 = new Callable<List<String>>() {

            @Override
            public List<String> call() throws Exception {
                ArrayList<String> strings = new ArrayList<>();
                return strings;
            }
        };

        Callable<List<String>> task3 = new Callable<List<String>>() {

            @Override
            public List<String> call() throws Exception {
                ArrayList<String> strings = new ArrayList<>();
                return strings;
            }
        };

        futures.add(executorService.submit(task1));
        futures.add(executorService.submit(task2));
        futures.add(executorService.submit(task3));

        ArrayList<Object> objects = new ArrayList<>();
        for (int i = 0; i < futures.size(); i++) {
            objects.add(futures.get(i).get());
        }
        executorService.shutdown();
        return objects;
    }

    private static <T extends Number,E extends Number> double add(T a, E b){
        return a.doubleValue() + b.doubleValue();
    }

    static class Point<T,E>{
        private T var;
        private E num;

        public void setVar(T var) {
            this.var = var;
        }

        public void setNum(E num) {
            this.num = num;
        }

        public T getVar() {
            return var;
        }

        public E getNum() {
            return num;
        }
    }









































}
