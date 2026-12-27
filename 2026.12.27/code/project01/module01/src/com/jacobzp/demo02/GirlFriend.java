package com.jacobzp.demo02;

/**
 * JavaBean类:女朋友类
 */
public class GirlFriend {

    /*
     * 属性: 用 private 修饰
     */
    private String name;    // 姓名
    private int age;    // 年龄
    private String gender;  // 性别


    /*
     * set 和 get 方法
     */
    public void setName(String n) {
        name = n;
    }
    public String getName() {
        return name;
    }

    public void setAge(int a) {
        if (a >= 18 && a <= 50) {
            age = a;
        } else {
            System.out.println("女朋友年龄不对,换个女朋友吧");
        }
    }
    public int getAge() {
        return age;
    }

    public void setGender(String g) {
        gender = g;
    }
    public String getGender() {
        return gender;
    }

}
