package com.nuist.homework.exc3;

import java.lang.reflect.Method;

public class ExceptionTest {
    public static void main(String[] args) {
        Test t1 = new SonOfTest();
        Test t2 = new SonOfText2();
        try {
/*            Method parentMethod = Test.class.getMethod("run");
            Method actualMethod = t1.getClass().getMethod("run");*/

/*            Class<?> parentDeclaring = parentMethod.getDeclaringClass();  // Parent
            Class<?> actualDeclaring = actualMethod.getDeclaringClass();  // Child

            System.out.println(parentDeclaring);
            System.out.println(actualDeclaring);*/
            if(t1.run()!=-1){
                System.out.println("子类重写父类的方法");
                t1.run();
            }else {
                throw new OverwriteException("子类没有重写父类方法");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if(t2.run()!=-1){
                System.out.println("子类重写父类的方法");
                t2.run();
            }else {
                throw new OverwriteException("子类没有重写父类方法");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
