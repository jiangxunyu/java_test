package com.xy.test;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

public class CustomData1 {
    private String field1;
    private String field2;

    public CustomData1(String field1, String field2) {
        this.field1 = field1;
        this.field2 = field2;
    }

    public String getField1() {
        return field1;
    }

    public String getField2() {
        return field2;
    }

    @Override
    public String toString() {
        return "CustomData{" +
                "field1=" + field1 +
                ", field2='" + field2 + '\'' +
                '}';
    }

    public static void main(String[] args) {
        List<CustomData1> dataList = new ArrayList<>();
        dataList.add(new CustomData1("1.1", "01"));
        dataList.add(new CustomData1("2.12", "02"));
        dataList.add(new CustomData1("3.12", "01"));
        dataList.add(new CustomData1("3.2", "01"));
        dataList.add(new CustomData1("1.2", "03"));
        dataList.add(new CustomData1("1.4", "03"));
        dataList.add(new CustomData1("3.10", "01"));
        dataList.add(new CustomData1("4.21", "01"));
        dataList.add(new CustomData1("2.2", "01"));
        dataList.add(new CustomData1("2.3", "01"));
        dataList.add(new CustomData1("1.1", "02"));
        dataList.add(new CustomData1("2.11", "01"));
        dataList.add(new CustomData1("3.12", "03"));
        dataList.add(new CustomData1("3.2", "03"));
        dataList.add(new CustomData1("3.13", "01"));
        dataList.add(new CustomData1("4.1", "01"));
        dataList.add(new CustomData1("1.2", "02"));
        dataList.add(new CustomData1("2.20", "01"));
        dataList.add(new CustomData1("2.22", "01"));
        dataList.add(new CustomData1("1.4", "02"));
        dataList.add(new CustomData1("3.1", "02"));
        dataList.add(new CustomData1("1.1", "03"));
        dataList.add(new CustomData1("3.1", "03"));
        dataList.add(new CustomData1("3.12", "02"));
        dataList.add(new CustomData1("3.2", "02"));
        dataList.add(new CustomData1("3.10", "02"));
        dataList.add(new CustomData1("1.2", "01"));
        dataList.add(new CustomData1("1.4", "01"));
        dataList.add(new CustomData1("2.12", "01"));
        dataList.add(new CustomData1("2.20", "02"));
        dataList.add(new CustomData1("2.22", "02"));
        dataList.add(new CustomData1("2.12", "03"));
        dataList.add(new CustomData1("3.1", "01"));
        dataList.add(new CustomData1("3.10", "03"));
        dataList.add(new CustomData1("2.10", "01"));
        dataList.add(new CustomData1("2.1", "01"));
        dataList.add(new CustomData1("2.21", "01"));
        dataList.add(new CustomData1("2.20", "03"));
        dataList.add(new CustomData1("2.22", "03"));
        // 添加其他数据到dataList

        // 使用自定义的Comparator进行排序
        Collections.sort(dataList, new CustomDataComparator1());

        // 输出排序后的结果
        for (CustomData1 data : dataList) {
            System.out.println(data);
        }
    }
}

class CustomDataComparator1 implements Comparator<CustomData1> {
    @Override
    public int compare(CustomData1 data1, CustomData1 data2) {
        int groupCompare = data1.getField2().compareTo(data2.getField2());
        if (groupCompare != 0) {
            return groupCompare;
        }

        return data1.getField1().compareTo(data2.getField1());
    }
}
