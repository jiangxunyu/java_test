package com.xy.泛型;

public class 多元泛型<K,V> {
    private K key;
    private V value;

    public K getKey() {
        return key;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }

    public static void main(String[] args) {
        多元泛型<String, Integer> t = new 多元泛型<>();
        t.setKey("张三");
        t.setValue(20);
    }

}
