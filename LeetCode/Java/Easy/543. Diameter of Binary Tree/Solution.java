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
    //height function mai hi modification krna h hamko
    // height function har node ki left height dega + right height dega
    //diameter = left + right ;
    // we will use a global variable to do that 
    int diameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diameter;
    }
    public int height(TreeNode root)
    {
        if(root==null)
        return 0 ;

        int left = height(root.left);
        int right = height(root.right);
        diameter = Math.max(diameter,left+right);
        return 1+Math.max(left,right);
    }
}