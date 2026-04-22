package com.xy.test;

import java.util.concurrent.ConcurrentHashMap;

/**
 * @Author: jxy
 * @DATE: 2021/2/1
 * @Description:
 **/
public class ConcurrentHashMapTest {
    public static void main(String[] args) {
        ConcurrentHashMap<String, String> hashMap = new ConcurrentHashMap<>();
        String s1 = hashMap.putIfAbsent("key1", "1");
        String s2 = hashMap.putIfAbsent("key1", "2");
        System.out.println(s1+" "+s2);
    }
}
