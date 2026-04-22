package com.xy.test;

import java.util.Stack;

/**
 * @Author: jxy
 * @DATE: 2020/12/16
 * @Description:
 **/
public class StackTest {
    //两个栈实现一个队列
    static class Queue<E>{
        private Stack<E> s1 = new Stack<>();
        private Stack<E> s2 = new Stack<>();
        //入队
        public void push(E val) {
            s1.push(val);
        }
        //出队
        public E poll() {
            while(s2.empty()){
                while(!s1.empty()) {
                    s2.push(s1.peek());
                    s1.pop();
                }
            }
            E val=s2.peek();
            s2.pop();
            return val;
        }
        //查看队头元素(与出队类似)
        //判断是否为空
        public boolean empty() {
            return s1.empty()&&s2.empty();
        }
    }

    public static void main(String[] args) {
        Queue<String> queue = new Queue<>();
        queue.push("a");
        queue.push("b");
        queue.push("c");
        String poll = queue.poll();
        System.out.println(poll);
    }
}
