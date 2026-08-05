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
 public TreeNode invertTree(TreeNode root) {
    if (root == null) {
      return null;
    }

    Set<TreeNode> seen = new HashSet<>();
    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);
    while (!queue.isEmpty()) {
      TreeNode current = queue.poll();
      TreeNode temp = current.left;
      current.left = current.right;
      current.right = temp;

      if (current.left != null && !seen.contains(current.left)) {
        queue.offer(current.left);
        seen.add(current.left);
      }
      if (current.right != null && !seen.contains(current.right)) {
        queue.offer(current.right);
        seen.add(current.right);
      }
    }

    return root;
  }
}
