package com.xy.反射;

import com.xy.泛型.Animal;

import java.lang.reflect.Field;

public class 反射test1 {
    public static void main(String[] args) throws ClassNotFoundException {
        Class<?> aClass = Class.forName("com/xy/泛型/Dog.java");
        Field[] declaredFields = aClass.getDeclaredFields();
    }
}
