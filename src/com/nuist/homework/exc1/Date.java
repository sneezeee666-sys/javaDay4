package com.nuist.homework.exc1;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class Date {
    public static void main(String[] args) {
        Calendar c=Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        java.util.Date targetDate = null;
        try {
            targetDate = sdf.parse("1997-01-01");
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        c.setTime(targetDate);
        c.add(Calendar.MONTH,100);
        String dateStr = sdf.format(c.getTime());
        System.out.println(dateStr);
    }
}
