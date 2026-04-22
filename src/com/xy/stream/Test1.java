package com.xy.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Author: jxy
 * @DATE: 2021/1/12
 * @Description:
 **/
public class Test1 {
    public static void main(String[] args) {
        //1.构建我们的list
        List<User> list= Arrays.asList(
                new User("钢铁侠",40,0,"华盛顿"),
                new User("蜘蛛侠",20,0,"华盛顿"),
                new User("赵丽颖",30,1,"湖北武汉市"),
                new User("詹姆斯",35,0,"洛杉矶"),
                new User("李世民",60,0,"山西省太原市"),
                new User("蔡徐坤",20,1,"陕西西安市"),
                new User("葫芦娃的爷爷",70,0,"山西省太原市")
        );
        List<User> collect = list.stream().filter(user -> user.getAge() >= 40).collect(Collectors.toList());
        System.out.println(collect);

        //去重
        List<User> list1= Arrays.asList(
                new User("钢铁侠",40,0,"华盛顿"),
                new User("钢铁侠",40,0,"华盛顿"),
                new User("蜘蛛侠",20,0,"华盛顿"),
                new User("赵丽颖",30,1,"湖北武汉市"),
                new User("詹姆斯",35,0,"洛杉矶"),
                new User("李世民",60,0,"山西省太原市"),
                new User("蔡徐坤",18,1,"陕西西安市"),
                new User("葫芦娃的爷爷",70,0,"山西省太原市")
        );
        List<User> collect1 = list1.stream().distinct().collect(Collectors.toList());
        System.out.println(collect1);
    }
}
