package com.pan.test3;

public class TestDog {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.setName("小白");
        d.setAge(2);
        System.out.println(d.getName()+','+d.getAge()+'岁');
        d.eat();
    }
}
