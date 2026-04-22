package com.xy.工具;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Scanner;

public class 根据日期生成文件 {

    public static void main(String[] args) {
        LocalDate currentDate = LocalDate.now();
        int year = currentDate.getYear();
        int month = currentDate.getMonth().getValue();
        //当前月份天数
        int days = currentDate.lengthOfMonth();
        List<Integer> dayList = new ArrayList<>();
        System.out.println("\n这是一个用来根据当前年月生成一个月的自定义文件程序：");
        System.out.println("==================输入生成文件位置，示例：E:\\test ==================");
        Scanner scanner = new Scanner(System.in);
        String dir = scanner.next();
        //生成文件
        System.out.println("==================输入文件后缀及后缀名，示例：test.txt ==================");
        String fileName = scanner.next();
        System.out.println("=================是否跳过周末及节假日 是：yes 否：no 默认跳过==================");
        scanner = new Scanner(System.in);
        String skip = scanner.nextLine();
        if (!"no".equals(skip)){
            //跳过周末及节假日
            for (int i = 1; i <= days; i++) {
                LocalDate of = LocalDate.of(year, month, i);
                String request = HolidayUtil.request(of.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                if ("0".equals(request)){
                    dayList.add(i);
                }
            }
        }else {
            for (int i = 1; i <= days; i++) {
                dayList.add(i);
            }
        }
        for (Integer integer : dayList) {
            File filePath = new File(dir);
            if (!filePath.exists()){
                boolean mkdirs = filePath.mkdirs();
                if (!mkdirs){
                    System.out.println("创建文件夹失败！");
                }
            }
            String filepath = year + "-" + month + "-" + integer + "-" + fileName;
            File file = new File(dir,filepath);
            if (!file.exists()){
                boolean newFile = false;
                try {
                    newFile = file.createNewFile();
                } catch (IOException e) {
                    System.out.println("文件创建失败！");
                }
                if (!newFile){
                    System.out.println("文件创建失败！");
                }
            }
        }
        System.out.println("==============文件生成完成===============");
    }
}
