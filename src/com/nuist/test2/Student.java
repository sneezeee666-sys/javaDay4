package com.nuist.test2;

public class Student {
    //使用final修饰成员变量
    private final String name;  //必须给默认值
    private final int[] scores;
    private Student(String name,int[] scores){
        this.name = name;
        this.scores = scores;
    }
    //或者在构造方法中给成员变量赋值
    //setter方法不行    因为setter可以反复调用


    public void changeScores(){
        //被final修饰的引用不可以指向其他对象,但是可以修改内部变量
        scores[0] = 100;
    }
}
