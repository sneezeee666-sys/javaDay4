package com.nuist.homework.exc2;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class Date extends java.util.Date {
    public static void main(String[] args) {
        Calendar c=Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        c.setTime(new Date());
        c.add(Calendar.MONTH,-5);
        int lastDay = c.getActualMaximum(Calendar.DAY_OF_MONTH);
        c.set(Calendar.DAY_OF_MONTH,lastDay-3);
        System.out.println(sdf.format(c.getTime()));

    }
}
