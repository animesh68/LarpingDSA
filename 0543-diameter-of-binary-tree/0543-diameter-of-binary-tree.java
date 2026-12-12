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
    int res = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        if(root == null) return 0;
        diameter(root);
        return res;
    }
    public int diameter(TreeNode root){
        if(root==null) return 0;

        int x = diameter(root.left);
        int y = diameter(root.right);

        int sum = x+y;
        res = Math.max(res,sum);

        return 1 + Math.max(x,y);
    }
}