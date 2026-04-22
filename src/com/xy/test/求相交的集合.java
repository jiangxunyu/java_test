package com.xy.test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

public class 求相交的集合 {

    public static void main(String[] args) {
        //1与2、4相交，2与1、4相交
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("2");
        list1.add("4");
        list1.add("5");
        ArrayList<String> list2 = new ArrayList<>();
        list2.add("1");
        list2.add("4");
        list2.add("5");
        ArrayList<String> list3 = new ArrayList<>();
        list3.add("1");
        list3.add("3");
        list3.add("5");
        ArrayList<String> list4 = new ArrayList<>();
        list4.add("1");
        list4.add("3");
        TheList a = new TheList("1", list1);
        TheList b = new TheList("2", list2);
        TheList c = new TheList("4", list3);
        TheList d = new TheList("5", list4);
        ArrayList<TheList> theLists = new ArrayList<>();
        theLists.add(a);
        theLists.add(b);
        theLists.add(c);
        theLists.add(d);
        ArrayList<Back> backs = new ArrayList<>();
        for (TheList theList : theLists) {
            String first = theList.getFirst();
            List<String> other = theList.getOther();
            for (String after : other) {
                Back back = new Back(first, after);
                backs.add(back);
            }
        }
        //back集合去重
        List<Back> newBackList = getNewBackList(backs);
        System.out.println(newBackList);
    }

    public static List<Back> getNewBackList(List<Back> backList){
        ArrayList<Back> returnBacks = new ArrayList<>(backList);
        ArrayList<Integer> integers = new ArrayList<>();
        for (int i = 0; i < backList.size(); i++) {
            if (integers.contains(i)){
                break;
            }
            Back next1 = backList.get(i);
            Iterator<Back> iterator = returnBacks.iterator();
            while (iterator.hasNext()){
                Back next = iterator.next();
                if (next1.getBefore().equals(next.getAfter()) && next1.getAfter().equals(next.getBefore()) ){
                    iterator.remove();
                    for (int i1 = 0; i1 < backList.size(); i1++) {
                        Back back = backList.get(i1);
                        if (back.getBefore().equals(next.getBefore()) && back.getAfter().equals(next.getAfter())){
                            integers.add(i1);
                        }
                    }
                }
            }
        }
        return returnBacks;
    }

    static class TheList{
        String first;
        List<String> other;

        TheList(String first,List<String> other){
            this.first = first;
            this.other = other;
        }

        public String getFirst() {
            return first;
        }

        public List<String> getOther() {
            return other;
        }
    }

    static class Back{
        String before;
        String after;

        Back(String before,String after){
            this.before = before;
            this.after = after;
        }
        public String getBefore() {
            return before;
        }

        public String getAfter() {
            return after;
        }
    }

}
