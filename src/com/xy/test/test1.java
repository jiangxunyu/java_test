//package com.xy.test;
//import java.lang.management.ManagementFactory;
//import java.util.Map;
//
//import com.sun.management.OperatingSystemMXBean;
//
///**
// * @Author: jxy
// * @DATE: 2021/1/5
// * @Description:
// **/
//public class test1 {
//    public static void main(String[] args) {
////        cpuLoad();
//        OSUtils osUtils = new OSUtils();
//        Map<?, ?> cpuinfo = osUtils.cpuinfo();
//        int disk = osUtils.disk();
//        int i = osUtils.cpuUsage();
//        int i1 = osUtils.memoryUsage();
//        System.out.println(2);
//    }
//    private static OperatingSystemMXBean osmxb = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
//    public static int cpuLoad() {
//        double cpuLoad = osmxb.getSystemCpuLoad();
//        int percentCpuLoad = (int) (cpuLoad * 100);
//        return percentCpuLoad;
//    }
//}
