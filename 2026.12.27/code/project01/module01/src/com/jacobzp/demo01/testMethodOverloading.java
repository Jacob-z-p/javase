package com.jacobzp.demo01;

/*
 * 测试: 方法重载的不同类型
 */
public class testMethodOverloading {

    public static void main(String[] args) {
    }


    public static int add(int a, int b) {
        return a + b;
    }
//    // 方法重载与返回值无关
//    public static double add(int a, int b) {
//        return a + b;
//    }

    // 方法重载之"个数不同"
    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    // 方法重载之"类型不同"
    public static double add(int a, double b) {
        return a + b;
    }

    // 方法重载之"顺序不同"
    public static double add(double b, int a) {
        return b + a;
    }

}
