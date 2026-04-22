package test;

/**
 * @author jxy
 * @date 2021/5/20
 * @Description 编写一个函数来查找字符串数组中的最长公共前缀。
 *
 * 如果不存在公共前缀，返回空字符串 ""。
 *
 * 示例 1：
 *
 * 输入：strs = ["flower","flow","flight"]
 * 输出："fl"
 */
public class 最长公共前缀 {
    public static void main(String[] args) {
        String s = longestCommonPrefix1(new String[]{"abcde", "abcd", "abc"});
        System.out.println(s);

        String s1 = longestCommonPrefix2(new String[]{"abcde", "abcd", "abc"});
        System.out.println(s1);
    }
    public static String longestCommonPrefix1(String[] strs) {
        if (strs==null || strs.length == 0){
            return "";
        }
        String longestCommonStr = strs[0];
        //从第二个开始
        for (int i = 1; i < strs.length; i++) {
            String str = strs[i];
            int length = Math.min(longestCommonStr.length(), str.length());
            int index = 0;
            while (index<length && longestCommonStr.charAt(index) == str.charAt(index)){
                index++;
            }
            longestCommonStr = longestCommonStr.substring(0,index);
        }
        return longestCommonStr;
    }

    public static String longestCommonPrefix2(String[] strs) {
        if (strs==null || strs.length == 0){
            return "";
        }
        //纵向比对
        int length = strs[0].length();
        for (int i = 0; i < length; i++) {
            for (int j = 1; j < strs.length; j++) {
                char ch = strs[0].charAt(i);
                /**
                 * 稍微留心一下就会发现，其实很多代码中都用到了如下这种反向判断思维，
                 * 就是不直接判断当满足什么条件可以继续进行判断，而是当不满足什么条件不进行判断
                 */
                if (i == strs[j].length() || strs[j].charAt(i) != ch){
                    return strs[0].substring(0,i);
                }
            }
        }
        return strs[0];
    }
}
