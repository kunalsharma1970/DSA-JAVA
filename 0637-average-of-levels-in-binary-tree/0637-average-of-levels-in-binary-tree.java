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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> ans = new ArrayList<>();
        if(root==null) return ans;
        Queue<TreeNode> q= new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int size=q.size();
            int res[]=new int[size];
            int left=0;
            while(size-->0){
                TreeNode t=q.poll();
                res[left]=t.val;
                left++;
                if(t.left!=null) q.add(t.left);
                if(t.right!=null) q.add(t.right);
            }
            double sum=0;
            for(int x:res) sum+=x;
            double avg=sum/res.length;
            ans.add(avg);
        }
        return ans;
    }
}