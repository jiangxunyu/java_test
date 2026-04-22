package test;

import java.util.Stack;

/**
 * @author jxy
 * @date 2021/5/27
 * @Description
 */
public class 最小栈的实现 {

    private static Stack<Integer> mainStack = new Stack<>();
    private static Stack<Integer> minStack = new Stack<>();

    public static void main(String[] args) throws Exception {
        最小栈的实现 stack = new 最小栈的实现();
        stack.push(4);
        stack.push(9);
        stack.push(7);
        stack.push(3);
        stack.push(6);
        stack.push(2);
        System.out.println(stack.getMin());
        stack.pop();
        stack.pop();
        stack.pop();
        System.out.println(stack.getMin());
    }
    //入栈操作
    public static void push(int element){
        mainStack.push(element);
        //如果辅助栈为空，或者新元素小于或等于辅助栈栈顶，则将新元素压入辅助栈
        if (minStack.empty() || element <= minStack.peek()){
            minStack.push(element);
        }
    }
    //出栈操作
    public static Integer pop(){
        //如果出栈元素和辅助栈栈顶元素值相等，辅助栈出栈
        if (mainStack.peek().equals(minStack.peek())){
            minStack.pop();
        }
        return mainStack.pop();
    }
    //获取栈的最小元素
    public static int getMin() throws Exception {
        if (mainStack.empty()){
            throw new Exception("stack is empty");
        }
        return minStack.peek();
    }
}
