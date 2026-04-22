package com.xy.小案例;

import java.util.*;

/**
 * @Author: jxy
 * @DATE: 2021/1/14
 * @Description: 模拟斗地主发牌
 **/
public class SendPokerTest {

    public static void main(String[] args) {
        //1.买牌
        //1.1定义一个双列集合，键:表示牌的编号，值:表示具体的牌．规则:编号越小，牌越小.
        Map<Integer,String> pokers = new HashMap<>() ;
        //1.2定义一个单列集合，存储所有牌的编号 用来洗牌
        List<Integer> list = new ArrayList<>();
        //1.3买牌动作，普通牌52张
        String[] colors = {"♣","♠","♦","♥"};
        String[] numbers = {"3","4","5","6","7","8","9","10","J","Q","K","A","2"};
        int num = 0;//牌的编号 重要
        //通过嵌套循环造普通牌
        for (String number : numbers) { //点数
            for (String color : colors) { //花色
                String poker = color + number;
                //将牌的编号，具体的牌放到双列集合中.
                pokers.put(num,poker);
                list.add(num);
                //每添加一张牌，编号要自增1.
                num++;
            }
        }
        //大小王
        //添加小王
        pokers.put(num,"小王");
        list.add(num++);
        //num++;
        //大王
        pokers.put(num,"大王");
        list.add(num++);
        //打印牌
        System.out.println("所有牌： " + pokers);
        System.out.println("所有的编号： " + list);

        //2.洗牌 shuffle
        Collections.shuffle(list);
        System.out.println("洗好牌后编号为： "+ list);
        //3.发牌
        //3.1定义4个集合，分别表示3个玩家(手上的牌)，底牌.
        List<Integer> liuyifei  = new ArrayList<>();
        List<Integer> zhaoliying  = new ArrayList<>();
        List<Integer> xiaohei  = new ArrayList<>();
        List<Integer> dipai  = new ArrayList<>();
        //3.2具体的发牌动作，将索引和3取模，决定发给谁.
        for (int i = 0; i < list.size(); i++) {
            //获取编号
            Integer pokernum  = list.get(i);
//            System.out.println(pokernum);
            if(i >= list.size() - 3){
                //dipai
                dipai.add(pokernum);
            } else if(i % 3 == 0){
                liuyifei.add(pokernum);
            }else if(i % 3 == 1){
                zhaoliying.add(pokernum);
            }else if(i % 3 == 2){
                xiaohei.add(pokernum);
            }
        }
        //3.3查看玩家，底牌的编号.
        System.out.println("刘亦菲： " + liuyifei);
        System.out.println("赵丽颖： " + zhaoliying);
        System.out.println("小黑： " + xiaohei);
        System.out.println("底牌： " + dipai);

        //4看牌
        System.out.println("----------------------");
        System.out.println("刘亦菲： " + printPoker(liuyifei,pokers));
        System.out.println("赵丽颖： " + printPoker(zhaoliying,pokers));
        System.out.println("小黑： " + printPoker(xiaohei,pokers));
        System.out.println("底牌： " + printPoker(dipai,pokers));
    }
    /**
     * 4.定义一个方法看牌
     * 方法名:printPoker
     * 参数列表: List<Integer>, Map<Integer,String>
     * 返回值:String
     */
    public static String printPoker(List<Integer> nums, Map<Integer,String> pokers){
        //1.对牌的编号进行升序排列.
        Collections.sort(nums);
        //2.遍历牌的编号集合，获取到每一个编号.
        StringBuilder sb = new StringBuilder();
        for (Integer num : nums) {//num就是要查找的具体牌的编号
            //3.根据编号去双列集合中查找该编号对应的具体牌.
            String poker = pokers.get(num);
            //4.将获取到的牌进行拼接
            sb.append(poker + " ");
        }
        //5．将最后拼接结果返回即可.
        String str = sb.toString();
        return str.trim();
    }
}
