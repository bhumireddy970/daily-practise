package com.src.arrays;

public class CanPlaceFlowers {
    public static boolean canPlaceFlowers2(int[] flowerbed, int n){
        if(n==0) return true;
        int counter=1;
        for(int num : flowerbed){
            counter=num==0?counter+1:0;
            if(counter==3){
                n-=1;
                if(n==0){
                    return true;
                }
                counter=1;
            }
        }
        return counter==2&&n==1;
    }
    public static boolean canPlaceFlowers(int[] flowerbed, int n) {
        if(n==0) return true;
        int l=flowerbed.length;
        if(l==1 && n==1 && flowerbed[0]==0) return true;
        if(flowerbed[0]==0 && flowerbed[1]==0)
        {
            flowerbed[0]=1;
            n--;
        }
        for(int i=1;i<l;i++)
        {
            if(i==l-1 && flowerbed[i]==0 && flowerbed[i-1]==0)
            {
                flowerbed[i]=1;
                n--;
            }
            else if(flowerbed[i]==0 && flowerbed[i-1]==0 && flowerbed[i+1]==0)
            {
                flowerbed[i]=1;
                n--;
            }
            if(n==0) return true;
        }
        return false;
    }


    public static void main(String[] args) {
        int[] flowerbed = new int[]{1, 0, 0, 0, 1};
        int n = 1;
        System.out.println(canPlaceFlowers2(flowerbed, n));
    }
}
