package test;

/**
 * @author jxy
 * @date 2021/5/25
 * @Description 给你一个有序数组 nums ，请你 原地 删除重复出现的元素，使每个元素 只出现一次 ，返回删除后数组的新长度。
 *
 * 不要使用额外的数组空间，你必须在 原地 修改输入数组 并在使用 O(1) 额外空间的条件下完成。
 */
public class 删除有序数组中的重复项 {

    public static void main(String[] args) {
        int[] arr = new int[]{0,0,1,1,2,2,4,5,5,6,7,7};
        int i = removeDuplicates(arr);
        System.out.println(i);
    }

    public static int removeDuplicates(int[] nums) {
        //因为是有序的数组，所以相对容易一些
        int n = nums.length;
        if (n == 0){
            return 0;
        }
        //数组下标是从0开始，第一位数字可以跳过，比较第二位数字，用到了前后指针
        int pre = 1;
        int suf = 1;
        while (suf<n){
            //后面的数字和前面的数字不相等
            if (nums[suf] != nums[suf-1]){
                nums[pre] = nums[suf];
                pre++;
            }
            suf++;
        }
        return nums.length;
//        return pre;
    }
}
