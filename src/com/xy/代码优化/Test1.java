package com.xy.代码优化;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * @Author: jxy
 * @DATE: 2021/1/12
 * @Description:
 **/
public class Test1 {
    public static void main(String[] args) {
        Map<String, String> studentMap = new HashMap<>();
        studentMap.put("张三", "男");
        studentMap.put("小红", "女");
        studentMap.put("李四", "男");
        ArrayList<String> list = new ArrayList<>();
        studentMap.forEach((name,sex)->{
            if (!name.equals("小红")){
                list.add(name);
            }
            System.out.println(name + " : " + sex);
        });
        System.out.println(list);
    }
}
