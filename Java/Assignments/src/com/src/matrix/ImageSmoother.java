package com.src.matrix;

import java.util.Arrays;

public class ImageSmoother {
    public static int[][] imageSmoother(int[][] img) {
        int m=img.length,n=img[0].length;
        int[][] res=new int[m][n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
                res[i][j]=sol(img,i,j);
        }
        return res;
    }

    public static int sol(int[][] img,int x,int y)
    {
        int m=img.length,n=img[0].length;
        int sum=0,count=0;
        for(int i=-1;i<=1;i++)
        {
            for(int j=-1;j<=1;j++)
            {
                int nx=x+i;
                int ny=y+j;
                if(nx<0 || nx>=m||ny<0||ny>=n) continue;
                sum+=img[nx][ny];
                count++;
            }
        }
        return sum/count;
    }

    public static void main(String[] args) {
        int[][] img = new int[][]{{100, 200, 100}, {200, 50, 200}, {100, 200, 100}};
        System.out.println(Arrays.deepToString(imageSmoother(img)));
    }
}
