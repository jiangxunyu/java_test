package test;

/**
 * @author jxy
 * @date 2021/5/25
 * @Description 给定一个排序数组和一个目标值，在数组中找到目标值，并返回其索引。如果目标值不存在于数组中，返回它将会被按顺序插入的位置。
 *
 * 你可以假设数组中无重复元素。
 */
public class 搜索插入位置 {
    public static void main(String[] args) {
        int[] arr = new int[]{1,2,2,3,3,3,4,4,6,6,7};
        int i = searchInsert(arr, 8);
        System.out.println(i);

        int[] arr1 = new int[]{1,2,3,4,5};
        int i1 = searchInsert1(arr1, 3);
        System.out.println(i1);

        int a = ((3-0)>>1)+0;
        System.out.println(a);
        int d = ((5-1)>>2)+1;
        System.out.println(d);
    }
    //傻逼写法
    public static int searchInsert(int[] nums, int target) {
        Integer number = null;
        boolean flag = false;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target){
                number = i;
                flag = true;
                break;
            }
        }
        if (!flag){
            Integer num = 0;
            //获取插入位置
            for (int i = 0; i < nums.length; i++) {
                num ++ ;
                if (target<=nums[i]){
                    number = i-1;
                    return number;
                }
                if (num>=nums.length){
                    return num+1;
                }
            }
        }
        return number;
    }
    //二分法查找
    public static int searchInsert1(int[] nums, int target) {
        int n = nums.length;
        int left = 0;
        int right = n-1;
        int ans = n;
        while (left<=right){
            int mid = ((right-left)>>1)+left;
            if (target<=nums[mid]){
                ans = mid;
                right = mid -1;
            }else {
                left = mid + 1;
            }
        }
        return ans;
    }
}
