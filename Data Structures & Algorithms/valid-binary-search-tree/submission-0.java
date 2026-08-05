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

  public boolean isValidBST(TreeNode root) {
    return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
  }

  private boolean validate(TreeNode node, long low, long high) {
    // Base case
    if (node == null) {
      return true;
    }
    // Check current node value against bounds
    // It must be strictly greater than low and strictly less than high to maintain BST properties
    if (node.val <= low || node.val >= high) {
      return false;
    }
    // Recursively validate left and right subtrees with updated bounds
    return validate(node.left, low, node.val) && validate(node.right, node.val, high);
  }
}
