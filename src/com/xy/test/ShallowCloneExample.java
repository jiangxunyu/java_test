package com.xy.test;

/**
 * 浅拷贝，对象属性的拷贝
 */
public class ShallowCloneExample implements Cloneable{
    private String a;

    private String b;

    private int[] arr;

    public ShallowCloneExample() {
        a = "1";
        b = "2";

        arr = new int[10];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }
    }

    public void set(int index, int value) {
        arr[index] = value;
    }

    public int get(int index) {
        return arr[index];
    }

    public String getA() {
        return a;
    }

    public void setA(String a) {
        this.a = a;
    }

    public String getB() {
        return b;
    }

    public void setB(String b) {
        this.b = b;
    }

    @Override
    protected ShallowCloneExample clone() throws CloneNotSupportedException {
        return (ShallowCloneExample) super.clone();
    }

    public static void main(String[] args) {
        ShallowCloneExample e1 = new ShallowCloneExample();
        ShallowCloneExample e2 = null;
        try {
            e2 = e1.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        e1.setA("a1");
        e1.set(2, 222);
        System.out.println(e2.getA());
        System.out.println(e2.get(2));
    }
}
