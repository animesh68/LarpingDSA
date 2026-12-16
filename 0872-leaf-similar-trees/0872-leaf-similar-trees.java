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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> nums1 = new ArrayList<>();
        ArrayList<Integer> nums2 = new ArrayList<>();
        solve(root1,nums1);
        solve(root2,nums2);
        return nums1.equals(nums2);
    }
    public void solve(TreeNode root, ArrayList<Integer> nums){
        if(root==null) return;
        if(root.left == null && root.right==null) nums.add(root.val);
        else{
            solve(root.left,nums);
            solve(root.right,nums);
        }
    }
}