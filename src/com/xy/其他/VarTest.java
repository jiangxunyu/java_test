import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.*;

public class VarTest {
    public static int staticVar = 0;

    public int instanceVar = 0;

    private static Vector<Integer> vector = new Vector<>();

    public VarTest() {
        staticVar++;

        instanceVar++;

        System.out.println("staticVar=" + staticVar + ",instanceVar=" + instanceVar);

    }

    public static void main(String[] args) throws Exception{
        for (int i = 0; i < 10; i++) {
            VarTest varTest = new VarTest();
        }
        String a = "1";
        String b = "1";
        System.out.println(a == b);
        System.out.println(a.equals(b));
        int ad = 0;
        Integer ac;
        System.out.println(ad);

        Integer ii = 250;
        Integer i1 = 250;
        System.out.println(ii.equals(i1));
        System.out.println(ii == i1);

        Parent parent = new Parent() {
            @Override
            String override(String a) {
                return null;
            }
        };

        Class<? extends Parent> aClass = parent.getClass();
        Constructor<?>[] constructors = aClass.getConstructors();

        Field[] declaredFields = aClass.getDeclaredFields();

        Method[] declaredMethods = aClass.getDeclaredMethods();
        for (Method declaredMethod : declaredMethods) {
            declaredMethod.setAccessible(true);
            Object a1 = declaredMethod.invoke(parent, "a");
        }

        Method method = aClass.getDeclaredMethod("override", String.class);
        method.invoke(parent, "aa");

        ArrayList<Integer> integers = new ArrayList<>();
        integers.add(1);

        LinkedList<String> strings = new LinkedList<>();
        strings.add("2");
        String a1 = strings.set(0, "a");
        System.out.println(a1);

        HashSet<String> strings1 = new HashSet<>();
        Iterator<String> iterator = strings1.iterator();

        LinkedHashMap<String, String> hashMap = new LinkedHashMap<>();

        Integer num = 0;
        while (num < 50){
            //这步也是个线程，跟下面两个threa抢夺线程，所以最后vector元素个数不一定是100个，可能是任意一个，可能随便加到哪一条就被下面的两个Thread线程抢走了
            for (int i = 0; i < 100; i++) {
                vector.add(i);
            }

            new Thread(() -> {
                synchronized (vector) {
                    for (int i = 0; i < vector.size(); i++) {
                        vector.remove(i);
                        System.out.println("11111111111111");
                    }
                }
            }).start();

            new Thread(() -> {
                synchronized (vector) {
                    for (int i = 0; i < vector.size(); i++) {
                        Integer integer = vector.get(i);
                        if (null == integer){
                            System.out.println("null");
                        }
                        System.out.println(integer);
                    }
                }
            }).start();

            num ++;
        }

        MyCallable myCallable = new MyCallable();
        FutureTask<Integer> integerFutureTask = new FutureTask<Integer>(myCallable);
        new Thread(integerFutureTask).start();

        ExecutorService executorService = Executors.newCachedThreadPool();
        Future<?> submit = executorService.submit(() -> {

        });
        Object o = submit.get();
        submit.cancel(true);

        FileInputStream fileInputStream = new FileInputStream("");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
        bufferedInputStream.read();
    }

    static class MyCallable implements Callable{

        @Override
        public Object call() throws Exception {
            return null;
        }
    }


}
