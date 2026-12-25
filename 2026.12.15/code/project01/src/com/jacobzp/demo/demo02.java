package com.jacobzp.demo;

public class demo02 {

    public static void main(String[] args) {
        /*
        动态初始化
        数组的遍历
        数组的修改
         */

        int[] arr = new int[5];
        System.out.println(arr);

        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
            System.out.println(arr[i]);
        }

    }

}
