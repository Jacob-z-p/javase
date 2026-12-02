package com.jacobzp.demo01;

import java.util.Scanner;

public class exercise02 {

    public static void main(String[] args) {
        /*
          需求: 数字 6 是真正伟大的数字，键盘录入两个整数。
          如果其中一个为 6，最终结果输出 true；
          如果它们的和为 6 的倍数，最终结果输出 true。
          其它情况输出 false
         */

        Scanner sc = new Scanner(System.in);

        // 键盘读入两个整数
        System.out.println("请输入第一个整数:");
        int numA = sc.nextInt();
        System.out.println("请输入第二个整数:");
        int numB = sc.nextInt();

        // 判断
        boolean result = (numA == 6 || numB == 6) || ((numA + numB) % 6 == 0);

        System.out.println("结果为: " + result);

    }

}
