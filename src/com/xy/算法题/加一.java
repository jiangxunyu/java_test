package test;

/**
 * @author jxy
 * @date 2021/5/25
 * @Description 给定一个由 整数 组成的 非空 数组所表示的非负整数，在该数的基础上加一。
 *
 * 最高位数字存放在数组的首位， 数组中每个元素只存储单个数字。
 *
 * 你可以假设除了整数 0 之外，这个整数不会以零开头。
 * 输入：digits = [1,2,3]
 * 输出：[1,2,4]
 * 解释：输入数组表示数字 123。
 *
 * 输入：digits = [4,3,2,1]
 * 输出：[4,3,2,2]
 * 解释：输入数组表示数字 4321。
 */
public class 加一 {
    public static void main(String[] args) {
//        int[] arr = new int[]{9,9,9};
//        int[] arr = new int[]{8,9,9};
//        int[] arr = new int[]{8,8,9};
//        int[] ints = plusOne(arr);
        int[] arr = new int[]{8,9,9};
        int[] ints1 = plusOne1(arr);
        for (int anInt : ints1) {
            System.out.println(anInt);
        }
    }
    //牛逼的解法
    public static int[] plusOne(int[] digits) {
        //数组转成数字
        for (int i = digits.length - 1; i >= 0; i--) {
            //从最后一位开始加一，结果等于10，则继续下一位加一
            digits[i]++;
            digits[i] = digits[i] % 10;
            //最后一个数加1不等于10，直接返回,等于10，说明要进一位，继续判断
            if (digits[i] != 0){
                return digits;
            }
        }
        digits = new int[digits.length + 1];
        digits[0] = 1;
        return digits;
    }
    public static int[] plusOne1(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] == 9) {
                digits[i] = 0;
            } else {
                digits[i] += 1;
                return digits;
            }

        }
        //如果所有位都是进位，则长度+1
        digits= new int[digits.length + 1];
        digits[0] = 1;
        return digits;
    }
}
