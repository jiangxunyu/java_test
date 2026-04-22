package com.xy.test;

import java.util.*;
import java.util.stream.Collectors;

class CustomData {
    private double value;
    private String label;

    public CustomData(double value, String label) {
        this.value = value;
        this.label = label;
    }

    public double getValue() {
        return value;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return "CustomData{" +
                "value=" + value +
                ", label='" + label + '\'' +
                '}';
    }
}

public class Main {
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
        // 创建一个Map用于分组
        Map<String, List<CustomData>> groupedData = new TreeMap<>();

        for (CustomData data : dataList) {
            groupedData
                    .computeIfAbsent(data.getLabel(), k -> new ArrayList<>())
                    .add(data);
        }

        // 对分组后的数据按自然顺序排序
        for (List<CustomData> group : groupedData.values()) {
            Collections.sort(group, Comparator.comparing(CustomData::getValue));
        }

        // 对第一个字段进行排序，排序规则为先按小数点前的正序排，然后按小数点后的数据
        // 对第一个字段进行排序，排序规则为先按小数点前的正序排，然后按小数点后的数据
        List<CustomData> result = new ArrayList<>();
        for (List<CustomData> group : groupedData.values()) {
            Collections.sort(group, (a, b) -> {
                String[] aParts = a.getLabel().split("\\.");
                String[] bParts = b.getLabel().split("\\.");
                int cmp = Integer.compare(Integer.parseInt(aParts[0]), Integer.parseInt(bParts[0]));
                if (cmp == 0) {
                    // 比较小数点后的部分，保留小数点后的最后一位0
                    String aDecimal = aParts.length > 1 ? aParts[1] : "0";
                    String bDecimal = bParts.length > 1 ? bParts[1] : "0";
                    cmp = aDecimal.compareTo(bDecimal);
                }
                return cmp;
            });
            result.addAll(group);
        }


        // 打印排序后的结果
        for (CustomData data : result) {
            System.out.println(data.getLabel() + " - " + data.getValue());
        }
    }
}
