package com.nuist.test3.exc;

public class Test {
    public static void test(int[] arr){
        try {
            for(int i = 0; i < arr.length; i++){
                if(arr[i] < 0){
                    throw new FindNegative("数组中存在负数");
                    //throw之后不要写任何代码
                }else {
                    System.out.println(arr[i]);
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,-4,5};
        test(arr);
    }
}





