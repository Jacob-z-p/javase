package com.jacobzp.demo02;

/**
 * 女朋友测试类
 */
public class GirlFriendTest {

    public static void main(String[] args) {
        // 创建女朋友对象
        GirlFriend gf1 = new GirlFriend("浅影阿",25,"女");

//        // 给女朋友添加姓名、年龄和性别
//        gf1.setName("浅影阿");
//        gf1.setAge(25);
//        gf1.setGender("女");

        // 输出女朋友的姓名、年龄和性别
        System.out.println(gf1.getName());
        System.out.println(gf1.getAge());
        System.out.println(gf1.getGender());
    }

}
