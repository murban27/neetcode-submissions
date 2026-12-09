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
    
   private int maxDiameter = 0;

    // Hlavní metoda: projde strom a vrátí nejdelší cestu (počet hran) mezi libovolnými dvěma uzly
    public int diameterOfBinaryTree(TreeNode root) {
        depth(root);
        return maxDiameter;
    }

    // Vrací počet hran z uzlu `node` dolů k nejvzdálenějšímu listu (pro null vrací 0)
    private int depth(TreeNode node) {
        if (node == null) return 0;

        int left = depth(node.left);   // nejdelší větev doleva
        int right = depth(node.right); // nejdelší větev doprava

        // Cesta "lomená" v aktuálním uzlu (zleva přes uzel doprava) má délku left + right
        maxDiameter = Math.max(maxDiameter, left + right);

        // Rodičovi vracím delší cestu dolů + 1 hranu vedoucí od rodiče sem
        return 1 + Math.max(left, right);
    }
}
