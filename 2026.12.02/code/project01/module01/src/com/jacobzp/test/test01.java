package com.jacobzp.test;

import java.util.Scanner;

public class test01 {

    public static void main(String[] args) {
        /*
        需求：键盘录入一个大于等于 2 的整数 x，计算并返回 x 的平方根
        结果只保留整数部分，小数部分被舍去
         */

        Scanner sc = new Scanner(System.in);

        System.out.println("读入一个整数: ");
        int number = sc.nextInt();

        for (int i = 1; i <= number; i++) {
            if (i * i > number) {
                System.out.println(i - 1);
                break;
            }
        }

    }

}
