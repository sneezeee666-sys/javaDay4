package com.nuist.test3;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Object o = null;
        //o.toString();  //Cannot invoke "Object.toString()" because "o" is null
        //运行时异常 空值异常

        //遇到错误情况
        //1.编译报错  比较容易解决 找到错误的更正代码即可
        //2.运行报错  设定了异常机制 来避免运行报错对代码整体性的影响
        //3.运行正常 但是结果和预期不一致 -----》 bug

        //java定义一套异常处理机制 以面向对象的方式 将所有常见的
        //异常情况定义为对应的异常类 在发生不同的场景的时候
        //创建对应的异常对象 并且抛出异常 开发者需要将抛出的异常对象进行捕获处理

        //int[] arr = new int[1];
        //System.out.println(arr[1]);
        //没有异常处理，无法运行
        //try catch机制：
        //try负责编写可能产生异常的语句
        //catch负责处理异常

        //run(1);
//
        try {
            test1();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        System.out.println(test2(1));

//        run(1);
        testJerk();



    }

    //异常相关关键字 finally throw throws
    //finally 不管异常抛出，finally中的代码都会被执行

    public static void test1() throws  Exception{
        test2();
    }
    public static void test2() throws  Exception{
        test3();
    }
    public static void test3() throws  Exception{

    }

    public static void test(int n){
        try{
            System.out.println(1/n);
        }catch (Exception e){
            System.out.println("除数不能为0");

        }finally {
            System.out.println("finally无论如何都执行");
        }
    }

    public static int test2(int n){
        try{
            System.out.println(1/n);
            System.exit(0);  //jvm强行退出  在实际开发中不要使用
            return 8;
        }catch (ArithmeticException e){
            System.out.println("捕获到了异常");
            return 6;
        }finally {
            System.out.println("finally");
            return 66;
        }//函数返回finally是最高优先级

    }

    public static void testJerk(){
        //throw主动抛出一个异常对象
        //获取键盘输入
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        try{
            if(name.equals("张三")){
                System.out.println("张三");
                //主动抛出
//                throw new Exception("发现请假的学生");
                throw new JerkException("find jerk student!");
                //系统自带异常无法满足时，可以定义自己的异常类 结合throw使用
            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    public static void run(int i) {
        //常见运行异常：
        //ArrayIndexOutOfBoundsException 数组越界异常
        //ArithmeticException 数学运算异常
        //NullPointerException 空指针异常
        //ClassCastException 类型转换异常
        //NumberFormatException 数字格式化异常
        //IOException IO异常
        //FileNotFoundException 文件未找到异常
        //InterruptedException 线程中断异常
        //SQLException SQL异常
        //Exception 异常

        //所有的运行异常 不影响编译（不强制要求try catch）
        //除了检查时异常：（不进行try catch）
        //Class.forName("com.nuist.test3.Test");
        //调用的时候如果不处理 ，或者没有继续向上throws 代码无法通过编译
        //处理方法就是try catch
        try {
            Class.forName("com.nuist.test3.Test");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }






        try {         //可能产生异常的代码
            //不能实际解决问题，但是可以保证代码的完整性
            int[] arr = new int[1];
            System.out.println(arr[i]);
        } catch (Throwable e) {
            System.out.println("数组越界异常");
        }
        //在代码可能出现多个不同异常的时候 为了避免try代码被跳过
        //需要尽可能对每一个产生异常的代码进行单独的处理
        try {
            System.out.println(1/0);
        }catch (Exception e){
            System.out.println("除数不能为0");
        }
        //在明确类型时，尽量使用子类类型进行异常捕捉

        System.out.println("程序继续执行");
    }


}




//异常处理总结：
//throw和throws的区别：
//throw表示抛出一个异常对象，在方法中使用
//throws在方法声明处使用 表示发生异常的可能
//两者都是消极的异常处理手段 最终还是要用try catch处理









