package com.src.Recursion;

import java.util.ArrayList;
import java.util.Collections;

public class RatinMaze {
    public static ArrayList<String> ratInMaze(int[][] maze) {
        ArrayList<String> list=new ArrayList<>();
        int n=maze.length;
        int[][] vis=new int[n][n];
        if(maze[0][0]==1)
        {
            vis[0][0]=1;
            sol(maze,0,0,n,vis,new String(),list);
        }
        Collections.sort(list);
        return list;
    }

    public static void sol(int[][] m,int i,int j,int n,int[][] vis,String move,ArrayList<String> list)
    {
        if(i==n-1 && j==n-1)
        {
            list.add(move);
            return;
        }

        if(i+1<n && vis[i+1][j]==0 && m[i+1][j]==1)
        {
            vis[i+1][j]=1;
            sol(m,i+1,j,n,vis,move+"D",list);
            vis[i+1][j]=0;
        }
        if(j+1<n && vis[i][j+1]==0 && m[i][j+1]==1)
        {
            vis[i][j+1]=1;
            sol(m,i,j+1,n,vis,move+"R",list);
            vis[i][j+1]=0;
        }
        if(j-1>=0 && vis[i][j-1]==0 && m[i][j-1]==1)
        {
            vis[i][j-1]=1;
            sol(m,i,j-1,n,vis,move+"L",list);
            vis[i][j-1]=0;
        }
        if(i-1>=0 && vis[i-1][j]==0 && m[i-1][j]==1)
        {
            vis[i-1][j]=1;
            sol(m,i-1,j,n,vis,move+"U",list);
            vis[i-1][j]=0;
        }
    }

    public static void main(String[] args) {
        int[][] maze = {
                {1, 1, 0, 0},
                {1, 1, 0, 1},
                {1, 1, 0, 0},
                {0, 1, 1, 1}
        };

        System.out.println(ratInMaze(maze));
    }
}
