package com.pan.test3;

public class Dog {
    private String name;
    private int age;
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setAge(int age){
        if (age > 0 && age < 15) {
            this.age = age;
        }
        else{
            System.out.println("请输入正确的年龄");
        }
    }
    public int getAge(){
        return age;
    }
    public void eat(){
        System.out.println(age + "岁的" + name  + "正在吃东西");
    }
}
