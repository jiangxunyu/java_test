package com.xy.test;

/**
 * @Author: jxy
 * @DATE: 2020/12/22
 * @Description:
 **/
public class OrderArray {
    private int[] intArray;
    private int length = 0; //数组元素个数

    //构造方法，传入数组最大长度
    public OrderArray(int max){
        intArray = new int[max];
    }

    //用二分法查找定位某个元素，如果存在则返回其下标，不存在则返回-1
    public int find(int target){
        int lowerBound = 0;  //搜索字段最小元素的下标
        int upperBound = length-1;  //搜索字段最大元素的下标
        int curIn;   //当前检测元素的下标

        if (upperBound<0){
            return -1; //如果数组为空，直接返回-1
        }

        while(true){
            curIn = (lowerBound+upperBound)/2;

            if (target == intArray[curIn]){
                return curIn;
            }else if(curIn == lowerBound){
                //在当前下标与搜索段的最小下标重合时，代表搜索段中只包含1个或2个元素，
                //如果低位元素和高位元素都不等于目标元素，证明数组中没有该元素，搜索结束
                if (target!=intArray[upperBound]){
                    return -1;
                }
            }else {  //搜索段中的元素至少有三个，且当前元素不等于目标元素
                if (intArray[curIn]<target){
                    //如果当前元素小于目标元素，则将下一个搜索段的最小下标置为当前元素的下标
                    lowerBound = curIn;
                }else {
                    //如果当前元素大于目标元素，则将下一个搜索段的最大下标置为当前元素的下标
                    upperBound = curIn;
                }
            }
        }
    }

    //插入
    public void insert(int elem){
        int location = 0;

        //判断应插入位置的下标
        for (;location<length;location++){
            if (intArray[location]>elem){
                break;
            }
        }
        //System.out.println(location);
        //将插入下标之后的所有元素后移一位
        for (int i=length;i>location;i--){
            intArray[i] = intArray[i-1];
        }
        //插入元素
        intArray[location] = elem;
        length++;
    }

    //删除某个指定的元素值，删除成功则返回true，否则返回false
    public boolean delete(int target){
        int index = -1;
        if ((index = find(target))!=-1){
            for (int i = 0; i < length - 1; i++) {
                //删除元素之后的所有元素前移一位
                intArray[i] = intArray[i+1];
            }
            length--;
            return true;
        }else {
            return false;
        }
    }

    //列出所有元素
    public void display(){
        for (int i = 0; i < length; i++) {
            System.out.println(intArray[i]+"\t");
        }
        System.out.println();
    }
}
