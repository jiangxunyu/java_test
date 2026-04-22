package com.xy.test;

import java.util.Optional;
import java.util.stream.Stream;

/**
 * @Author: jxy
 * @DATE: 2020/12/31
 * @Description:
 **/
public class OptionalTest {
    public static void main(String[] args) {
        Stream<String> names = Stream.of("Mamurudu", "Okanbi", "Oduduwa");
        Optional<String> longest = names.filter(name -> name.startsWith("L")).findFirst();
        longest.ifPresent(name -> {
            String s = name.toUpperCase();
            System.out.println("The longest name is "+ s);
        });

        Optional<String> s = longest.map(String::toUpperCase);
        System.out.println(s);
//        String s1 = s.get();
//        System.out.println(s1);

        String s2 = longest.orElse("没有满足条件的值");
        System.out.println(s2);

        String s1 = longest.orElseGet(() -> {
            return "没有满足条件的值";
        });
        System.out.println(s1);


        // 1、创建一个包装对象值为空的Optional对象
        Optional<String> optStr = Optional.empty();
        // 2、创建包装对象值非空的Optional对象
        Optional<String> optStr1 = Optional.of("optional");
        // 3、创建包装对象值允许为空的Optional对象
        Optional<String> optStr2 = Optional.ofNullable(null);

        Student student = null;
        Student student1 = new Student("张三",59);
        Student student2 = new Student("李四",60);
        //如果为空则不打印
        Optional.ofNullable(student).ifPresent(u ->  System.out.println("The student name is : " + u.getName()));

        Optional.ofNullable(student).filter(u -> u.getScore()>60).ifPresent(u -> System.out.println("不及格"));
        Optional.ofNullable(student2).filter(u -> u.getScore()>=60).ifPresent(u -> System.out.println("及格"));

        Optional<String> s3 = Optional.ofNullable(student1).map(u -> u.getName());
        System.out.println(s3);

        Optional<String> s4 = Optional.ofNullable(student2).flatMap(u -> Optional.ofNullable(u.getName()));
        System.out.println(s4);

        String name = Optional.ofNullable(student).map(u -> u.getName()).orElse("Unkown");

        String s5 = Optional.ofNullable(student).map(u -> u.getName()).orElseGet(() -> "unkown");

    }

    static class Student{
        String name;
        Integer score;

        public Student (){
        }
        public Student(String name,Integer score){
            this.name = name;
            this.score = score;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getScore() {
            return score;
        }

        public void setScore(Integer score) {
            this.score = score;
        }
    }
}
