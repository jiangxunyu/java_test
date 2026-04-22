package com.xy.test;

import java.io.File;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.List;

import com.sun.management.OperatingSystemMXBean;

/**
 * 获取windows系统信息（CPU,内存,文件系统）
 *
 * @author libing
 */

public class WindowsInfoUtil {
    private static OperatingSystemMXBean osmxb = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();

    public static void main(String[] args) {
        int cpu = getCpu();
        System.out.println(cpu);

//        System.out.println(getCpuRatioForWindows());
        System.out.println(getMemery());
        System.out.println(getDisk());
    }

    public static int getCpu(){
        int cpuRatioForWindows = 0;
        cpuRatioForWindows = getCpuRatioForWindows();
        if (cpuRatioForWindows<=0){
            cpuRatioForWindows = getCpu();
        }
        return cpuRatioForWindows;
    }

    // 获取内存使用率
    public static String getMemery() {
//        OperatingSystemMXBean osmxb = (OperatingSystemMXBean) ManagementFactory
//                .getOperatingSystemMXBean();
//        // 总的物理内存+虚拟内存
////        long totalvirtualMemory = osmxb.getTotalSwapSpaceSize();
////        // 剩余的物理内存
////        long freePhysicalMemorySize = osmxb.getFreePhysicalMemorySize();
////        Double compare = (Double) (1 - freePhysicalMemorySize * 1.0
////                / totalvirtualMemory) * 100;
////        String str = "内存已使用:" + compare.intValue() + "%";
        //获取内存
        double totalvirtualMemory = osmxb.getTotalPhysicalMemorySize();
        double freePhysicalMemorySize = osmxb.getFreePhysicalMemorySize();
        double value = freePhysicalMemorySize/totalvirtualMemory;
        int percentMemoryLoad = (int) ((1-value)*100);
        return percentMemoryLoad+"%";
    }

    // 获取文件系统使用率
    public static List<String> getDisk() {
        // 操作系统
        List<String> list = new ArrayList<String>();
        for (char c = 'A'; c <= 'Z'; c++) {
            String dirName = c + ":/";
            File win = new File(dirName);
            if (win.exists()) {
                long total = (long) win.getTotalSpace();
                long free = (long) win.getFreeSpace();
                Double compare = (Double) (1 - free * 1.0 / total) * 100;
                String str = c + ":盘  已使用 " + compare.intValue() + "%";
                list.add(str);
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
        return percentCpuLoad;
//        return "CPU使用率:" + percentCpuLoad + "%";
    }
}
