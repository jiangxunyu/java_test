package test;

import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;

/**
 * @author jxy
 * @date 2021/5/20
 * @Description 给定一个只包括 '('，')'，'{'，'}'，'['，']' 的字符串 s ，判断字符串是否有效。
 *
 * 有效字符串需满足：
 *
 * 左括号必须用相同类型的右括号闭合。
 * 左括号必须以正确的顺序闭合。
 *
 * 我们遍历给定的字符串 ss。当我们遇到一个左括号时，我们会期望在后续的遍历中，有一个相同类型的右括号将其闭合。
 * 由于后遇到的左括号要先闭合，因此我们可以将这个左括号放入栈顶。
 *
 * 当我们遇到一个右括号时，我们需要将一个相同类型的左括号闭合。此时，我们可以取出栈顶的左括号并判断它们是否是相同类型的括号。
 * 如果不是相同的类型，或者栈中并没有左括号，那么字符串 ss 无效，返回 \text{False}False。
 * 为了快速判断括号的类型，我们可以使用哈希表存储每一种括号。哈希表的键为右括号，值为相同类型的左括号。
 */
public class 有效的括号 {
    public static void main(String[] args) {
        boolean valid = isValid("{}(){}{{{(())}}}");
        System.out.println(valid);
    }

    public static boolean isValid(String s) {
        int n = s.length();
        if (n%2==1){
            return false;
        }
        HashMap<Character, Character> pairs = new HashMap<Character, Character>() {{
            put(')', '(');
            put('}', '{');
            put(']', '[');
        }};
        Deque<Character> stack = new LinkedList<>();
        for (int i = 0;i<n;i++){
            char ch = s.charAt(i);
            //如果当前为右括号
            if (pairs.containsKey(ch)){
                //栈为空或者栈顶元素不等于值
                if (stack.isEmpty()||stack.peek() != pairs.get(ch)){
                    return false;
                }
                stack.pop();
            }else {
                //左括号入栈
                stack.push(ch);  //push内部调用的是addFirst(e);这个方法，见名知义
            }
        }
        return stack.isEmpty();
    }
}
