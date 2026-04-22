package com.xy.test;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Stream.of;

/**
 * @Author: jxy
 * @DATE: 2021/1/27
 * @Description: StringJoiner类
 **/
public class StringJoinerTest {
    public static void main(String[] args) {
        //delimiter 分隔符的意思
        StringJoiner sj = new StringJoiner("Hello");
        sj.add("World");
        sj.add("Java");
        sj.add("!");
        System.out.println(sj.toString());

        StringJoiner sj1 = new StringJoiner(":", "[", "]");

        sj1.add("Hello").add("World").add("Java");
        System.out.println(sj1.toString());

        ArrayList<Object> list = new ArrayList<>();
        list.add("hello");
        list.add("world");
        list.add("java");
//        String a = list.stream().collect(Collectors.j).toString();

    }
}
