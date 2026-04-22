package 泛型;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        Info<String> i = new InfoImpl<>("汤姆");
        System.out.println(i.getVar());

        Info1<Integer> i1 = new Info1<>() ;

        Class<String> aClass = (Class<String>) Class.forName("java.lang.String");

        //这里不用Integer.class是因为会抛 InstantiationException 实例化异常，这是jvm规定的，Integer没有无参构造方法，必须指定一个数，String不会有这个问题
        String object = Test.getObject(String.class);
        System.out.println(object);

        //两种方式
        String object1 = Test.getObject(aClass);
        System.out.println(object1);

        //泛型擦除
        ArrayList<String> list1 = new ArrayList<String>();
        list1.add("abc");

        ArrayList<Integer> list2 = new ArrayList<Integer>();
        list2.add(123);

        System.out.println(list1.getClass() == list2.getClass()); //true

        String aa = Test.towParams(String.class, "aa");
        System.out.println(aa);

        double add1 = add(1, 3);
    }

    public static  <T> T getObject(Class<T> c) throws InstantiationException, IllegalAccessException {
        return c.newInstance();
    }

    public static <T,E> T towParams(Class<T> t,E e) throws InstantiationException, IllegalAccessException {
        return (T) e;
    }

    class A{};

    class B extends A{};

    public static void funC(List<? extends A> listA){};

    public static void funD(List<B> listB){
        funC(listB);
    }

    //指定类型上限
    static class Info1<T extends Number>{
        private T var ;        // 定义泛型变量
        public void setVar(T var){
            this.var = var ;
        }
        public T getVar(){
            return this.var ;
        }
        public String toString(){    // 直接打印
            return this.var.toString() ;
        }
    }

    static class InfoImpl<T> implements Info<T>{

        private T var;

        public InfoImpl(T var){
            this.setVar(var);
        }

        public void setVar(T var){
            this.var = var ;
        }

        @Override
        public T getVar() {
            return this.var;
        }
    }

    interface Info<T> {

        public T getVar();
    }

    private static <T extends Number> double add(T a, T b) {
        System.out.println(a + "+" + b + "=" + (a.doubleValue() + b.doubleValue()));
        return a.doubleValue() + b.doubleValue();
    }
}































































































