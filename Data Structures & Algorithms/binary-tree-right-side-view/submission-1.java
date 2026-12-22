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
    private List<Integer> list;
    private void dfs(TreeNode node,int depth){
        if(node == null){
            return;
        }
        if(list.size() == depth){
        list.add(node.val);
        }

        dfs(node.right,depth+1);
        dfs(node.left,depth+1);

    }
    public List<Integer> rightSideView(TreeNode root) {
        list = new ArrayList<>();
        dfs(root,0);
        return list;

        
    }
}
