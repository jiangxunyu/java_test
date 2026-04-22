package test;

/**
 * @author jxy
 * @date 2021/5/20
 * @Description 给你一个整数 x ，如果 x 是一个回文整数，返回 true ；否则，返回 false 。
 *
 * 回文数是指正序（从左向右）和倒序（从右向左）读都是一样的整数。例如，121 是回文，而 123 不是。
 *
 */
public class 回文数 {
    public static void main(String[] args) {
        boolean palindrome = isPalindrome(12321);
        System.out.println(palindrome);
    }

    public static boolean isPalindrome(int x) {
        //当x<0,x不是回文数,如果最后一位是0，同样也不是回文数
        if (x<0||(x%10 == 0&&x != 0)){
            return false;
        }
        int revertedNumber = 0;
        while (x>revertedNumber){
            revertedNumber = revertedNumber*10+x%10;
            x = x/10;
        }
        return x == revertedNumber/10 || x == revertedNumber;
    }
}
