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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans= new ArrayList<>();
        List<Integer> list= new ArrayList<>();
        if(root==null) return ans;
        int sum=0;
        path(root,ans,list,sum,targetSum);
        return ans;
    }
    public void path(TreeNode root,List<List<Integer>> ans,List<Integer>list,int sum,int targetSum){
        if(root==null) return ;
        sum+=root.val;
        list.add(root.val);
        if(root.left==null && root.right==null){
            if(sum==targetSum){
                ans.add(new ArrayList<>(list));
                list.remove(list.size()-1);
                return;
            }
        }
        path(root.left,ans,list,sum,targetSum);
        path(root.right,ans,list,sum,targetSum);
        list.remove(list.size()-1);


    }
}