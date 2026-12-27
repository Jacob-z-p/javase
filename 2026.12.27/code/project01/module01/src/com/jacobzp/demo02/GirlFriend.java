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
     * 构造方法
     */
    public GirlFriend() { }
    public GirlFriend(String name, int age, String gender) {
        setName(name);
        setAge(age);
        setGender(gender);
    }

    /*
     * set 和 get 方法
     */
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }

    public void setAge(int age) {
        if (age >= 18 && age <= 50) {
            this.age = age;
        } else {
            System.out.println("女朋友年龄不对,换个女朋友吧");
        }
    }
    public int getAge() {
        return this.age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    public String getGender() {
        return this.gender;
    }

}
