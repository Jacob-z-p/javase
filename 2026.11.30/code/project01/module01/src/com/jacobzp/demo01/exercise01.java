package com.jacobzp.demo01;

import java.util.Scanner;

public class exercise01 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个三位数: ");
        int num = sc.nextInt();

        System.out.println(num + "的个位为: " + num % 10);
        System.out.println(num + "的十位为: " + num / 10 % 10);
        System.out.println(num + "的百位为: " + num / 10 / 10 % 10);

    }

}
