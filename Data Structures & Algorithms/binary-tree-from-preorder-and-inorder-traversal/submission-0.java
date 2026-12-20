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
     
        int preindex =0;
        HashMap<Integer, Integer> map = new HashMap<>();

    public TreeNode buildTree(int[] pre, int[] in) {

        for(int i=0; i< in.length ; i++){
            map.put(in[i], i);
        }

        return dfs(pre, 0 , in.length -1);
                
    }

    private TreeNode dfs(int[] pre, int l , int r){

        if(l > r) return null;
        int root_val = pre[preindex++];
        TreeNode root = new TreeNode(root_val);
        int mid = map.get(root_val);
        root.left = dfs(pre,l,mid -1);
        root.right = dfs(pre,mid+1, r);

        return root;
    }
}
