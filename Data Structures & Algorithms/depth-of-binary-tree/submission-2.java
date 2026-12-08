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
    public int maxDepth(TreeNode root) {


        Stack<TreeNode> stk = new Stack<>();
        HashMap<TreeNode, Integer> map = new HashMap<>();
        int diameter =0;

        if(root != null)
        stk.push(root);


        while(!stk.isEmpty()){

            TreeNode node = stk.peek();

            if(node.left != null && !map.containsKey(node.left)){
                stk.push(node.left);
            }
            else if(node.right != null && !map.containsKey(node.right)){
                stk.push(node.right);
            }
            else{
            stk.pop();
            int left_h = map.getOrDefault( node.left,0) ;
            int right_h = map.getOrDefault( node.right ,0) ;

            map.put( node , 1+ Math.max(left_h, right_h));

           // diameter = Math.max(diameter , left_h + right_h);
            }
        }

        return map.getOrDefault(root, 0);
    }
}
