package com.src.string;

import java.util.ArrayList;
import java.util.List;

public class BaseballGame {
    public int calPoints(String[] operations) {
        List<Integer> list=new ArrayList<>();
        for(String s: operations)
        {
            if(s.equals("+"))
                list.add(list.get(list.size()-1)+list.get(list.size()-2));
            else if(s.equals("D"))
                list.add(list.get(list.size()-1)*2);
            else if(s.equals("C"))
                list.remove(list.size()-1);
            else
                list.add(Integer.valueOf(s));

        }
        int sum=0;
        for(int num : list)
            sum+=num;
        return sum;
    }
}
