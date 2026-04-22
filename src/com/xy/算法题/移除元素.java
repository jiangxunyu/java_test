package test;

/**
 * @author jxy
 * @date 2021/5/25
 * @Description 给你一个数组 nums 和一个值 val，你需要 原地 移除所有数值等于 val 的元素，并返回移除后数组的新长度。
 *
 * 不要使用额外的数组空间，你必须仅使用 O(1) 额外空间并 原地 修改输入数组。
 *
 * 元素的顺序可以改变。你不需要考虑数组中超出新长度后面的元素。
 */
public class 移除元素 {
    public static void main(String[] args) {
        int[] arr = new int[]{0,0,1,1,2,2,4,5,5,6,7,7};
        int val = 4;
        int i = removeElement(arr, val);
        System.out.println(i);
    }

    public static int removeElement(int[] nums, int val) {
        int n = nums.length;
        int left = 0;
        for (int right = 0; right < n; right++) {
            if (nums[right] != val) {
                nums[left] = nums[right];
                left++;
            }
        }
        return left;
    }
}
