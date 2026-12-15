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
    public List<Integer> inorderTraversal(TreeNode root) {
              if(root==null)
      {
          return new ArrayList<>();
      }
      return inorder(new ArrayList<>(),root);
    }
    public List<Integer>inorder(List<Integer>arrays,TreeNode node)
    {
        if(node==null)
        {
            return arrays;
        }
        if(node.left!=null)
        {
            inorder(arrays,node.left);
        }
        arrays.add(node.val);
        return inorder(arrays,node.right);
    }
    }
