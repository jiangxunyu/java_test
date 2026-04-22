package com.xy.test2;

import java.io.File;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.sun.management.OperatingSystemMXBean;

/**
 * @Author: jxy
 * @DATE: 2021/1/5
 * @Description: 获取windows系统信息（CPU,内存,文件系统）
 **/
public class WindowsInfoUtil {
    private static OperatingSystemMXBean osmxb = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();

    public static void main(String[] args) {
        System.out.println(getCpuRatioForWindows());
        System.out.println(getMemery());
        System.out.println(getDisk());
    }

    // 获取内存使用率
    public static String getMemery() {
        //获取内存
        double totalvirtualMemory = osmxb.getTotalPhysicalMemorySize();
        double freePhysicalMemorySize = osmxb.getFreePhysicalMemorySize();
        double value = freePhysicalMemorySize/totalvirtualMemory;
        int percentMemoryLoad = (int) ((1-value)*100);
        return percentMemoryLoad+"%";
    }

    // 获取磁盘使用率
    public static List<Map<String,Object>> getDisk() {
        // 操作系统
        List<Map<String,Object>> list = new ArrayList<>();
        for (char c = 'A'; c <= 'Z'; c++) {
            String dirName = c + ":/";
            File win = new File(dirName);
            if (win.exists()) {
                HashMap<String, Object> map = new HashMap<>();
                Long total = (Long) win.getTotalSpace();
                Long free = (Long) win.getFreeSpace();
                int remainCapacity = (int) (free/(1024*1024*1024));
                Double compare = Double.valueOf(String.format("%.1f",(1 - free * 1.0 / total) * 100));
                map.put("disk",c+"盘");
                map.put("remainCapacity",remainCapacity);
                map.put("usage",compare);
                list.add(map);
            }
        }
        return list;
    }

    // 获得cpu使用率
    public static int getCpuRatioForWindows() {
        //获取CPU
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        double cpuLoad = osmxb.getSystemCpuLoad();
        int percentCpuLoad = (int) (cpuLoad * 100);
        if (percentCpuLoad<=0){
            percentCpuLoad = getCpuRatioForWindows();
        }
        return percentCpuLoad;
    }
}
