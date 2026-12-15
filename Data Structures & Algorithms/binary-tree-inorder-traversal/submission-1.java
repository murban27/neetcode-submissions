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
        ArrayList arrayList=new ArrayList();
      inorder(arrayList,root);
      return arrayList;
    }
    public void inorder(List<Integer>arrays,TreeNode node)
    {
        if(node==null)
        {
            return;
        }
        if(node.left!=null)
        {
            inorder(arrays,node.left);
        }
        arrays.add(node.val);
        inorder(arrays,node.right);
    }   
}