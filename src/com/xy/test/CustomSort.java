package com.xy.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CustomSort {
    public static void main(String[] args) {
        List<String> dataList = new ArrayList<>();
        dataList.add("1.1");
        dataList.add("1.2");
        dataList.add("1.4");
        dataList.add("3.1");
        dataList.add("2.12");
        dataList.add("3.12");
        dataList.add("3.2");
        dataList.add("3.10");
        dataList.add("2.20");
        dataList.add("2.22");
        dataList.add("4.21");
        dataList.add("2.10");
        dataList.add("2.11");
        dataList.add("3.13");
        dataList.add("4.1");
        dataList.add("2.1");
        dataList.add("2.21");
        dataList.add("2.2");
        dataList.add("2.3");
        dataList.add("2.4");
        dataList.add("2.9");

        Collections.sort(dataList, (str1, str2) -> {
            String[] parts1 = str1.split("\\.");
            String[] parts2 = str2.split("\\.");

            // 首先按小数点前面的数字升序排列
            int compare1 = Integer.compare(Integer.parseInt(parts1[0]), Integer.parseInt(parts2[0]));

            if (compare1 == 0) {
                // 如果小数点前面的数字相同，再按小数点后面的数字升序排列
                int compare2 = Integer.compare(Integer.parseInt(parts1[1]), Integer.parseInt(parts2[1]));
                return compare2;
            }
            return compare1;
        });

        for (String data : dataList) {
            System.out.println(data);
        }
    }
}
