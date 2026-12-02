package com.jacobzp.demo01;

import java.util.Scanner;

public class exercise03 {

    public static void main(String[] args) {
        /*
         * 需求: 输入三个整数，获取其中的最大值
         */

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int maxFromAAndB = (a > b) ? a : b;
        int maxFromABAndC = (maxFromAAndB > c) ? maxFromAAndB : c;

        System.out.println("最大的值为: " + maxFromABAndC);
    }

}
