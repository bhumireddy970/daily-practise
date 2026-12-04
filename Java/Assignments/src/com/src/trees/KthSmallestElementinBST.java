package com.src.trees;

import java.util.Stack;

public class KthSmallestElementinBST {
    public int kthSmallest(TreeNode root, int k) {
        Stack<TreeNode> st=new Stack<>();
        TreeNode curr=root;
        while(curr!=null || !st.isEmpty())
        {
            if(curr!=null)
            {
                st.push(curr);
                curr=curr.left;
            }
            else{
                curr=st.pop();
                k--;
                if(k==0) return curr.val;
                curr=curr.right;
            }
        }
        return -1;
    }
}
