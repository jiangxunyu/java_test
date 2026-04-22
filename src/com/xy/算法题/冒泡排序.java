package test;

import java.util.Arrays;

/**
 * @author jxy
 * @date 2021/5/26
 * @Description
 */
public class 冒泡排序 {
    public static void main(String[] args) {
//        int[] array = new int[]{5,8,6,3,9,2,1,7};
//        sort1(array);
        int[] array = new int[]{3,4,2,1,5,6,7,8};
        sort2(array);
        System.out.println(Arrays.toString(array));
    }
    //初版
    public static void sort(int array[]){
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                int temp = 0;
                if (array[j]>array[j+1]){
                    temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                }
            }
        }
    }
    //优化第一版
    public static void sort1(int array[]){
        for (int i = 0; i < array.length - 1; i++) {
            //有序标记，每一轮的初始值都是true
            boolean isSorted = true;
            for (int j = 0; j < array.length - i - 1; j++) {
                int temp = 0;
                if (array[j]>array[j+1]){
                    temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                    //因为有元素进行交换，所以不是有序的
                    isSorted = false;
                }
            }
            if (isSorted){
                break;
            }
        }
    }
    //优化第二版  头秃
    public static void sort2(int array[]){
        //最后一次交换的位置
        int lastExchangeIndex = 0;
        //无序数组的边界，每次比较只需要比到这里为止，初始为数组长度
        int sortBorder = array.length - 1;
        for (int i = 0; i < array.length - 1; i++) {
            //有序标记，每一轮的初始值都是true
            boolean isSorted = true;
            for (int j = 0; j < sortBorder; j++) {
                int temp = 0;
                if (array[j]>array[j+1]){
                    temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                    //因为有元素进行交换，所以不是有序的
                    isSorted = false;
                    // 更新为最后一次交换元素的位置
                    lastExchangeIndex = j;
                }
            }
            sortBorder = lastExchangeIndex;
            if (isSorted){
                break;
            }
        }
    }
}
