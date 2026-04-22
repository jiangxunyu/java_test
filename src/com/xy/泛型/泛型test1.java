package com.xy.泛型;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * @Author: jxy
 * @DATE: 2021/1/14
 * @Description:
 **/
public class 泛型test1 {

    // 可以
    public static Class<?> clazz;
    // 不可以，因为 T 需要指定类型
//    public static Class<T> clazzT;

    static int countLegs (List<? extends Animal > animals ) {
        int retVal = 0;
        for ( Animal animal : animals )
        {
            retVal += animal.countLegs();
        }
        return retVal;
    }

    static int countLegs1 (List< Animal > animals ){
        int retVal = 0;
        for ( Animal animal : animals )
        {
            retVal += animal.countLegs();
        }
        return retVal;
    }

    static int countLegs2 (List< Dog > animals ){
        int retVal = 0;
        for ( Animal animal : animals )
        {
            retVal += animal.countLegs();
        }
        return retVal;
    }

    private static <T> void test(List<? super T> dst, List<T> src){
        for (T t : src) {
            dst.add(t);
        }
    }

    private static <T> List<T> test1(List<? super T> list,List<T> tList){
        for (T t : tList) {
            list.add(t);
        }
        return tList;
    }

    private static <T> List<?> test2(List<? extends Animal> list,List<Animal> tList){
        return null;
    }

    public static void main(String[] args) throws IllegalAccessException, InstantiationException {
        List<Dog> dogs = new ArrayList<>();
        ArrayList<Animal> animals = new ArrayList<>();
        // 不会报错
        countLegs(dogs);
        // 报错
//        countLegs1(dogs);
        //报错
//        countLegs2(animals);

        test(animals,dogs);

        //clazz可以为任何class类型
        clazz = 泛型test1.class;
        clazz = Animal.class;
        System.out.println(clazz);
    }
}
