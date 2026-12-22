package com.src.math;

public class DayoftheWeek {
    public static String dayOfTheWeek(int day, int month, int year) {
        String[] days={"Sunday","Monday","Tuesday","Wednesday","Thursday","Friday","Saturday"};
        int[] months={0,3,0,3,2,3,2,3,3,2,3,2,3};

        if(isLeapYear(year)) months[2]=1;

        int res=4;

        for(int i=1971;i<year;i++)
        {
            if(isLeapYear(i)) res+=2;
            else res+=1;
        }

        for(int i=1;i<month;i++)
            res+=months[i];

        res+=day;

        return days[res%7];
    }

    public static boolean isLeapYear(int year){
        return (year%4==0 && year%100!=0) || (year%400==0);
    }

    public static void main(String[] args) {
        int day = 30;
        int month = 3;
        int year = 2026;
        System.out.println(dayOfTheWeek(day, month, year));
    }
}
