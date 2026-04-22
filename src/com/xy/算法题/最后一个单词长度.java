package test;

/**
 * @author jxy
 * @date 2021/5/25
 * @Description 给你一个字符串 s，由若干单词组成，单词之间用空格隔开。返回字符串中最后一个单词的长度。如果不存在最后一个单词，请返回 0 。
 *
 * 单词 是指仅由字母组成、不包含任何空格字符的最大子字符串。
 */
public class 最后一个单词长度 {
    public static void main(String[] args) {
        String str = "May Buddha let us meet in my most beautiful hours meet";
        int i = lengthOfLastWord(str);
        System.out.println(i);
    }

    public static int lengthOfLastWord(String s) {
        String trim = s.trim();
        String[] s1 = trim.split(" ");
        return s1[s1.length-1].length();
    }
}
