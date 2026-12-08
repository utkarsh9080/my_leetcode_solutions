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
        StringBuilder s1 = new StringBuilder();
        StringBuilder s2 = new StringBuilder();
        containssame(root1, s1);
        containssame(root2, s2);
        return s1.toString().equals(s2.toString());
    }
    private void containssame(TreeNode node, StringBuilder leaves) {
        if (node == null) return;
        if (node.left == null && node.right == null) {
            leaves.append(node.val).append(',');
            return;
        }
        containssame(node.left, leaves);
        containssame(node.right, leaves);
    }
}