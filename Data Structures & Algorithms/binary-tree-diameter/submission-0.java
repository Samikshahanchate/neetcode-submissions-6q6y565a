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
    public int diameterOfBinaryTree(TreeNode root) {
        
        Stack <TreeNode> stk = new Stack<>();

        HashMap <TreeNode, Integer> map = new HashMap<>();

        if(root == null) return 0;

        int dia = 0;

        stk.push(root);

        while(!stk.isEmpty()){

            TreeNode node = stk.peek();

            if(node.left != null && !map.containsKey(node.left)){
                    stk.push(node.left);
            }
            else if(node.right != null && !map.containsKey(node.right)){
                stk.push(node.right);
            }

            else {
                stk.pop();
            int left_h = map.getOrDefault(node.left,0);
            int right_h = map.getOrDefault(node.right, 0);
            
            map.put(node, Math.max(left_h, right_h) +1);
            dia = Math.max( dia, (left_h + right_h));
            
            }
        }

        return dia;

    }
}
