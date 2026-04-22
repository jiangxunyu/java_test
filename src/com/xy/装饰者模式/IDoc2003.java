package com.xy.装饰者模式;

public interface IDoc2003 {
    void show();

    default void show1(){
        System.out.println(1);
    }
}
