package com.pan.test4;

public class Test {
    public static void main(String[] args) {
        Student s = new Student();
        Student ss = new Student("小王",19,"男",180);
        System.out.println(ss.getName());
        System.out.println(ss.getAge());
        System.out.println(ss.getGender());
        System.out.println(ss.getHeight());
    }
}
