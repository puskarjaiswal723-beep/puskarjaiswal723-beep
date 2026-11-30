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
    public boolean isEvenOddTree(TreeNode root) {
        boolean even=true;
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        q.add(null);
        int prev=-1;
        while(!q.isEmpty()){
            TreeNode curr=q.poll();
            if(curr==null){
                even=!even;
                prev=-1;
                if(q.isEmpty()){
                    break;
                }
                else{
                    q.add(null);
                }
            }
            else{
                if(even){
                    if(curr.val%2==0 || (prev!=-1 && prev>=curr.val)){
                        return false;
                    }
                }
                else{
                    if(curr.val%2==1 || (prev!=-1 && prev<=curr.val)){
                        return false;
                    }
                }
                if(curr.left!=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }
                prev=curr.val;
            }
        }
    return true;}
}