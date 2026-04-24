package com.nuist.test2;

public class TestStatic {
    //静态属性和非静态属性加载顺序的问题
    //静态属性优于非静态属性加载
    public String name;
    public static String name1="569";
    public TestStatic(String name){
        this.name = name;
        System.out.println("构造方法执行");
    }
    public static void showName(){
        System.out.println(name1);
    }
    {
        System.out.println("实例代码块执行，每次创建对象时执行");
    }
    static {
        System.out.println("静态代码块执行,全局只进行一次，并且可以访问其他属性");
        System.out.println(name1);
    }
}
