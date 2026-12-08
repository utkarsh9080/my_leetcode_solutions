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
// class Solution {
//     public int maxDepth(TreeNode root) {
//         if(root==null) return 0;
//         Queue<TreeNode> dfs = new ArrayDeque<>();
//         dfs.add(root);
//         int count=0;
//         while(!dfs.isEmpty()){
//             int levelsize = dfs.size();
//             for(int i=0;i<levelsize;i++){
//                 TreeNode node = dfs.poll();
//                 if(node.left != null) dfs.add(node.left);
//                 if(node.right != null) dfs.add(node.right);
//             }
//             count++;
//         }
//         return count;
//     }
// }



class Solution {
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;

        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        return 1 + Math.max(left, right);
    }
}