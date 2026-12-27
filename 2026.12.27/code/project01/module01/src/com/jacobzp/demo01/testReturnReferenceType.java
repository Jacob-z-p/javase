package com.jacobzp.demo01;

public class testReturnReferenceType {
    public static void main(String[] args) {
        int[] arr = new int[]{1,2,3,4,5,6,7,8,9,10};
        int[] copyArr = copyOfRange(arr, 2, 5);
        System.out.println("copyArr: " + copyArr);
    }

    public static int[] copyOfRange(int[] arr, int from, int to) {
        int[] newArr = new int[to - from];
        for (int i = from; i < to; i++) {
            newArr[i-from] = arr[i];
        }
        System.out.println("newArr: " + newArr);
        return newArr;
    }

}
