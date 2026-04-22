package test;

/**
 * @author jxy
 * @date 2021/5/25
 * @Description 给你两个字符串 haystack 和 needle ，
 * 请你在 haystack 字符串中找出 needle 字符串出现的第一个位置（下标从 0 开始）。如果不存在，则返回  -1 。
 */
public class 实现strStr {
    public static void main(String[] args) {
        String haystack = "May Buddha let us meet in my most beautiful hours,meet";
        String needle = "meet";
        int i = strStr1(haystack, needle);
        System.out.println(i);

        int i1 = haystack.indexOf(needle);
        System.out.println(i1);
    }

    public static int strStr(String haystack, String needle) {
        int length = needle.length();
        int length1 = haystack.length();
        for (int i = 0; i < length1-length; i++) {
            if (haystack.substring(i,i+length).equals(needle)){
                return i;
            }
        }
        return -1;
    }

    //暴力匹配
    public static int strStr1(String haystack, String needle) {
        int length = needle.length();
        int length1 = haystack.length();
        for (int i = 0; i < length1 - length; i++) {
            boolean flag = true;
            for (int j = 0; j < length; j++) {
                if (haystack.charAt(i+j) != needle.charAt(j)){
                    flag = false;
                    break;
                }
            }
            if (flag){
                return i;
            }
        }
        return -1;
    }
}
