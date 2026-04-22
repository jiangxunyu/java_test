package com.xy.test;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

public class CustomDataComparator implements Comparator<CustomData> {
    @Override
    public int compare(CustomData data1, CustomData data2) {
        int groupCompare = data1.getLabel().compareTo(data2.getLabel());
        if (groupCompare != 0) {
            return groupCompare;
        }

        int field1Compare = Double.compare(data1.getValue(), data2.getValue());
        if (field1Compare != 0) {
            return field1Compare;
        }

        String[] parts1 = String.valueOf(data1.getValue()).split("\\.");
        String[] parts2 = String.valueOf(data2.getValue()).split("\\.");

        int intPart1 = Integer.parseInt(parts1[0]);
        int intPart2 = Integer.parseInt(parts2[0]);
        int decimalPart1 = Integer.parseInt(parts1[1]);
        int decimalPart2 = Integer.parseInt(parts2[1]);

        if (intPart1 != intPart2) {
            return Integer.compare(intPart1, intPart2);
        } else {
            return Integer.compare(decimalPart1, decimalPart2);
        }
    }

    public static void main(String[] args) {
        List<CustomData> dataList = new ArrayList<>();
        dataList.add(new CustomData(1.1, "01"));
        dataList.add(new CustomData(2.12, "02"));
        dataList.add(new CustomData(3.12, "01"));
        dataList.add(new CustomData(3.2, "01"));
        dataList.add(new CustomData(1.2, "03"));
        dataList.add(new CustomData(1.4, "03"));
        dataList.add(new CustomData(3.10, "01"));
        dataList.add(new CustomData(4.21, "01"));
        dataList.add(new CustomData(2.2, "01"));
        dataList.add(new CustomData(2.3, "01"));
        dataList.add(new CustomData(1.1, "02"));
        dataList.add(new CustomData(2.11, "01"));
        dataList.add(new CustomData(3.12, "03"));
        dataList.add(new CustomData(3.2, "03"));
        dataList.add(new CustomData(3.13, "01"));
        dataList.add(new CustomData(4.1, "01"));
        dataList.add(new CustomData(1.2, "02"));
        dataList.add(new CustomData(2.20, "01"));
        dataList.add(new CustomData(2.22, "01"));
        dataList.add(new CustomData(1.4, "02"));
        dataList.add(new CustomData(3.1, "02"));
        dataList.add(new CustomData(1.1, "03"));
        dataList.add(new CustomData(3.1, "03"));
        dataList.add(new CustomData(3.12, "02"));
        dataList.add(new CustomData(3.2, "02"));
        dataList.add(new CustomData(3.10, "02"));
        dataList.add(new CustomData(1.2, "01"));
        dataList.add(new CustomData(1.4, "01"));
        dataList.add(new CustomData(2.12, "01"));
        dataList.add(new CustomData(2.20, "02"));
        dataList.add(new CustomData(2.22, "02"));
        dataList.add(new CustomData(2.12, "03"));
        dataList.add(new CustomData(3.1, "01"));
        dataList.add(new CustomData(3.10, "03"));
        dataList.add(new CustomData(2.10, "01"));
        dataList.add(new CustomData(2.1, "01"));
        dataList.add(new CustomData(2.21, "01"));
        dataList.add(new CustomData(2.20, "03"));
        dataList.add(new CustomData(2.22, "03"));
        // 添加其他数据到dataList

        // 使用自定义的Comparator进行排序
        Collections.sort(dataList, new CustomDataComparator());

        // 输出排序后的结果
        for (CustomData data : dataList) {
            System.out.println(data);
        }
    }
}
