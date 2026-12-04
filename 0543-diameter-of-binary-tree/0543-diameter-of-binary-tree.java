/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int ans=0;
    public int diameterOfBinaryTree(TreeNode root) {
        dia(root);
        return ans;
    }
    public int dia(TreeNode root){
        if(root==null) return 0;
        int left=dia(root.left);
        int right=dia(root.right);
        ans=Math.max(ans,left+right);
        return 1+Math.max(left,right);
    }
}