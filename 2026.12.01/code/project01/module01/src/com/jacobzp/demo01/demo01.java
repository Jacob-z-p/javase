package com.jacobzp.demo01;

public class demo01 {

    public static void main(String[] args) {
        short a = 200;
        byte b = (byte) a;
        System.out.println(b); // 56

        byte c = -63;
        System.out.println(c << 1);
    }

}
