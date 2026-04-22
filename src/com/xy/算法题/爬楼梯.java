package test;

import javax.xml.soap.Node;

/**
 * @author jxy
 * @date 2021/5/25
 * @Description 假设你正在爬楼梯。需要 n 阶你才能到达楼顶。
 *
 * 每次你可以爬 1 或 2 个台阶。你有多少种不同的方法可以爬到楼顶呢？
 *
 * 注意：给定 n 是一个正整数。
 */
public class 爬楼梯 {
    public static void main(String[] args) {
        int i = climbStairs(5);
        System.out.println(i);
    }

    //很好，没看懂
    public static int climbStairs(int n) {
        //仔细想想，其实可以看作数字求和得到相同结果的组合个数，这个数字是固定的1和2
        int p = 0, q = 0, r = 1;
        for (int i = 1; i <= n; ++i) {
            p = q;
            q = r;
            r = p + q;
        }
        return r;
    }
}
