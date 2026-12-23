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
    List<Integer> res;
    int num = 0;
    private void dfs(TreeNode node,int max){
        if(node == null){
            return;
        }
        if(node.val >= max){
        res.add(node.val);
        }
        max = Math.max(node.val,max);

        dfs(node.left,max);
        dfs(node.right,max);


    }
    public int goodNodes(TreeNode root) {
        res = new ArrayList<>();
        dfs(root,root.val);
        return res.size();
        
    }
}
