package com.nuist.test2;

public class Test {
    //访问修饰符
    //private default protected public 的区别
    //final
    //如果被final修饰的类，不可以被继承
    //如果被final修饰的方法不可以被重写
    //如果被final修饰的变量不可以被修改
    //被final修饰的引用不可以指向其他对象,但是可以修改内部变量
    //static 修饰变量 变量叫做静态变量
    //修饰方法 函数叫做静态方法
    //在java的内部类 static修饰的内部类叫做静态内部类

    public final void run(){
        System.out.println("running");
    }

    public static void main(String[] args) {
        Stu s = new Stu();
        s.sno = 1;
        s.name = "张三";
//        s.classNo = 569;
//        静态变量应该用类名，变量名访问
        //如果在当前类中 类名可以省略
        //Stu.classNo = 369;

        TestStatic ts = new TestStatic("张三");
        TestStatic ts2 = new TestStatic("张三");
        TestStatic ts3 = new TestStatic("张三");
        TestStatic ts4 = new TestStatic("张三");
        //在所有的静态属性中 不可以使用super 和 this的关键字
    }



}
