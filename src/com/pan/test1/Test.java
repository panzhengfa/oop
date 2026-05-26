package com.pan.test1;

public class Test {
    public static void main(String[] args) {
        Dog d = new Dog ();
        d.name = "李钰洁";
        d.age = 19;
        
        d.weight = 55;
        d.color = "white";
        System.out.println("小狗"+d.name+"的年龄是"+d.age+"岁,体重"+d.weight+"kg,颜色"+d.color);

    }
}
