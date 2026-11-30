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
    class Pair{
        int ht;
        TreeNode node;
        Pair(int ht,TreeNode root){
            this.ht=ht;
            this.node=root;
        }
    }
    Pair dfs(TreeNode root){
        if(root==null){
            return new Pair(0,null);
        }
        if(root.left==null && root.right==null){
            return new Pair(1,root);
        }
        Pair left=dfs(root.left);
        Pair right=dfs(root.right);
        if(left.ht==right.ht){
            return new Pair(left.ht+1,root);
        }
        else if(left.ht>right.ht){
            left.ht++;
            return left;
        }
        else{
            right.ht++;
            return right;
        }
       
    }
    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        return dfs(root).node;
    }
}