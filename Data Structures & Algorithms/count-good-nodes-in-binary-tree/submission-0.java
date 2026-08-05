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
  public int goodNodes(TreeNode root) {
    return dfs(root, Integer.MIN_VALUE);
  }

  private int dfs(TreeNode node, int maxSoFar) {
    // Base case
    if (node == null) {
      return 0;
    }
    // Check if current node is a good node
    int isGoodNode = (node.val >= maxSoFar) ? 1 : 0;
    // Update the max value for the path
    int nextMax = Math.max(maxSoFar, node.val);
    // Recurse on left and right subtrees and sum up the good nodes
    return isGoodNode + dfs(node.left, nextMax) + dfs(node.right, nextMax);
  }
}