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
    TreeNode xparent = null;
    TreeNode yparent = null;
    int xdepth = -1;
    int ydepth = -1;

    public boolean isCousins(TreeNode root, int x, int y) {
        dfs(root,null,0,x,y);
        return (xparent != yparent) && (xdepth == ydepth);
    }

    public void dfs(TreeNode root,TreeNode rootparent,int depth,int x,int y){
        if(root == null){
            return;
        }
        if(x == root.val){
            xparent = rootparent;
            xdepth = depth;
        }
        if(y == root.val){
            yparent = rootparent;
            ydepth = depth;
        }

        dfs(root.left,root,depth+1,x,y);
        dfs(root.right,root,depth+1,x,y);
    }
}