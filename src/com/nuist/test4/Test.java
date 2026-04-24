package com.nuist.test4;


import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.SimpleTimeZone;
import java.util.logging.SimpleFormatter;

//系统常用类
//字符串相关 String StringBuffer StringBuilder

//日期类 Date SimpleDateFormat  Calendar
//封装类 Integer Double Float Long Boolean Byte Short Character BigDecimal--->mysql:decimal
//数学类 Math
//其他类 Random  Scanner
public class Test {
    public static void main(String[] args) {
        //数学类
        /*System.out.println(Math.E);
        System.out.println(Math.PI);
        System.out.println(Math.abs(-5));
        System.out.println(Math.ceil(5.1));
        System.out.println(Math.floor(5.1));
        System.out.println(Math.round(5.1));
        System.out.println(Math.sqrt(5));
        System.out.println(Math.pow(2,2));*/

//        //random 随机数
//        Random r = new Random();
//        //100 -> [0,100)
//        int num = r.nextInt(100);

        //Scanner 在连续获取控制台输入的时候 如果使用next（）方法 可能会跳过文本输入获取
        //全部使用nextLine（）方法

        //基本类型的数据 进行运算时只依赖于运算符号 没有办法像对象一样 通过方法实现操作
        //java给所有的基本类型 提供了对应的封装类
        //装箱：基本类型 -> 对象
        //拆箱：对象 -> 基本类型
        //在很多场景中 装箱都是自动完成
        /*Integer i = 1;
        int j = 1;
        Integer a=j;*/
        //java中为所有整形创建了Integer对象常量池技术
        //常量池中保存的字符串常量和部分类型封装类的值
/*        Integer i =1;
        Integer j =1;
        System.out.println(i==j);
        System.out.println(i.equals(j));
        //java中规定整形的封装类，通过=直接赋值 数据存放在常量池中
        //常量之中不重复 所以地址也相同

        //但是
        //只有-128~127之间 的数据会存放在常量池中
        //超出这个范围 会在堆内存中
        Integer c = 128;
        Integer d = 128;
        System.out.println(c==d);
        System.out.println(c.equals(d));

        //Integer尽量使用=创建

        Integer e = new Integer(1);
        Integer f = new Integer(1);
        System.out.println(e==f);*/

//        在很多时候基本类型和封装类型的转换 不需要开发者完成

      /*  Integer a = 1;
        System.out.println(Integer.parseInt("123")+a); */  //字符串转化为int


        /*Short a = 1;
        Integer b = 1;
        System.out.println(a.equals(b));
        System.out.println((int)a==b);*/
/*//  转换
        System.out.println(Character.toLowerCase('A'));
        System.out.println(Character.toUpperCase('a'));
//        判断 大小写
        System.out.println(Character.isLowerCase('a'));
        System.out.println(Character.isUpperCase('A'));
//        判断 数字？ 字符？
        System.out.println(Character.isDigit('1'));
        System.out.println(Character.isLetter('a'));
        System.out.println(Character.isLetterOrDigit('a'));*/


        //浮点型封装类Float Double

//        System.out.println(Float.parseFloat("1.1"));
//        System.out.println(Double.parseDouble("1.1"));

        //BigDecimal
      /*  BigDecimal a = new BigDecimal("1.1234556778");
        //BigDecimal 通常用于高精度的小数运算 或是和 mysql的decimal匹配
        //保留部分位数
        System.out.println(a.setScale(5,BigDecimal.ROUND_CEILING));
*/
        //date
/*        Date d = new Date(); //无参构造 创建一个当前时间的对象
        System.out.println(d);
        //计算机的事件原点是 1970年1月1日 00:00:00
        //中国地区是东八区 1970年1月1日 08:00:00
        *//*Date d1 = new Date(0);
        System.out.println(d1);
        Date d2 = new Date(99999999L);
        System.out.println(d2);*//*

        //SimpleDateFormat
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String dateStr = sdf.format(d);
        System.out.println(dateStr);
        //转换为你期望的格式
        String dateString = "2022-02-22 22:22:22";
        Date targetDate = null;
        try {
            targetDate = sdf.parse(dateString);
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println(targetDate);*/


        //Calendar 日历类 用于日期计算
        Calendar c = Calendar.getInstance();
        //给日历绑定一个日期
//        当前时间
        c.setTime(new Date());
        //         指定时间
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date targetDate = null;
        try {
            targetDate = sdf.parse("2022-02-22 22:22:22");
        } catch (Exception e) {
            e.printStackTrace();
        }
        c.setTime(targetDate);
        //使用set方式。month是0-11
        c.set(2022,1,22,22,22,22);
        //也可以进行时间的运算
        //重置为当前时间
        c.setTime(new Date());
        System.out.println(sdf.format(c.getTime()));
        c.add(Calendar.MONTH,1);
        System.out.println(sdf.format(c.getTime()));
        c.add(Calendar.MONTH,-1);
        //计算当前月的第一天
        c.set(Calendar.DAY_OF_MONTH,1);
        c.setTime(new Date());
        //计算当前周的第一天
        c.set(Calendar.DAY_OF_WEEK,1);
        System.out.println(sdf.format(c.getTime()));
        c.setTime(new Date());














    }
    public static Integer test(Integer i){
        int b=i+1;
        return b;

    }


}
