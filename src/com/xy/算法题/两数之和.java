package test;

import java.util.HashMap;

/**
 * @author jxy
 * @date 2021/5/12
 * @Description
 * 给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 的那 两个 整数，并返回它们的数组下标。
 *
 * 你可以假设每种输入只会对应一个答案。但是，数组中同一个元素在答案里不能重复出现。
 *
 * 你可以按任意顺序返回答案。
 *
 * 示例 1：
 *
 * 输入：nums = [2,7,11,15], target = 9
 * 输出：[0,1]
 * 解释：因为 nums[0] + nums[1] == 9 ，返回 [0, 1] 。
 */
public class 两数之和 {
    //方法一
    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j=i+1; j < nums.length; j++) {
                int a = nums[i]+ nums[j];
                if (a==target){
                    return new int[]{i,j};
                }
            }
        }
        return null;
    }

    /**
     * 方法二：
     * 注意，因为这里只需要存数组的下标，
     * 所以hashMap里的键值对对应的分别是数组的值和下标，有点意思
     * 之所以这样是因为查map的键比查map的值快的多
     * 麻的设计的也太巧妙了
     */
    public static int[] twoSum1(int[] nums, int target){
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (hashMap.containsKey(target-nums[i])){
                return new int[]{hashMap.get(target-nums[i]),i};
            }
            hashMap.put(nums[i],i);
        }
        return null;
    }

    public static void main(String[] args) {
        long start1 = System.currentTimeMillis();
        int[] result = twoSum(new int[]{2, 7, 11, 15}, 9);
        long end1 = System.currentTimeMillis();
        long start2 = System.currentTimeMillis();
        int[] result1 = twoSum1(new int[]{2, 7, 11, 15}, 9);
        long end2 = System.currentTimeMillis();

        System.out.println(end1-start1);
        System.out.println(end2-start2);
    }
}
