package com.xy.test2;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * @Author: jxy
 * @DATE: 2021/1/6
 * @Description:
 **/
public class InetAddressInUse {
    public static void main(String[] args){
        try {
            InetAddress ip4 = Inet4Address.getLocalHost();
            System.out.println(ip4.getHostAddress());
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
    }
}
