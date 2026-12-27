package com.jacobzp.demo04;

public class StudentTest {
    public static void main(String[] args) {
        Student stu = new Student();
        System.out.println(stu);
        System.out.println(stu.getName() + "..." + stu.getAge());
        stu.setName("jacobzp");
        stu.setAge(20);
        System.out.println(stu.getName() + "..." + stu.getAge());
    }
}
