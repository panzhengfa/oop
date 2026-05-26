package com.pan.test2;

public class Test {
    public static void main(String[] args) {
        Teacher t = new Teacher();
        t.name ="🐷李钰洁🐷";
        t.age = 19;
        System.out.println(t.name+t.age+'岁');
        t.teach();
        t.eat();
        t.sleep();
    }
}
