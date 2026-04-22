package com.xy.test;

import java.util.Arrays;
import java.util.Comparator;

public class DecimalSort {
    public static void main(String[] args) {
        String[] data = {
                "1.1", "1.2", "1.4", "3.1", "2.12", "3.12", "3.2", "3.10",
                "2.20", "2.22", "4.21", "2.10", "2.11", "3.13", "4.1",
                "2.1", "2.21", "2.2", "2.3", "2.4", "2.9"
        };

        Arrays.sort(data, new DecimalComparator());

        for (String value : data) {
            System.out.println(value);
        }
    }
}

class DecimalComparator implements Comparator<String> {
    @Override
    public int compare(String s1, String s2) {
        String[] parts1 = s1.split("\\.");
        String[] parts2 = s2.split("\\.");

        // 按小数点前面的数字升序排列
        int result = Integer.compare(Integer.parseInt(parts1[0]), Integer.parseInt(parts2[0]));

        // 如果小数点前面的数字相同，按小数点后面的数字升序排列
        if (result == 0) {
            result = Integer.compare(Integer.parseInt(parts1[1]), Integer.parseInt(parts2[1]));
        }

        return result;
    }
}