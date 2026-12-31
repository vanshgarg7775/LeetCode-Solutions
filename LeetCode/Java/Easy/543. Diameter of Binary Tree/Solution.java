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
class Solution
 {
    int maxdiameter =0;
    public int diameterOfBinaryTree(TreeNode root) {
        inorder(root);
        return maxdiameter;
    }
    public void inorder(TreeNode root)
    {
        if(root==null)
        return;
                maxdiameter=Math.max(maxdiameter,diameter(root));

        inorder(root.left);
        inorder(root.right);
    }

    public int diameter(TreeNode root)
    {
         int left = hieght(root.left);
        int right = hieght(root.right);
        return left+right ;
    }
    public int hieght(TreeNode root)
    {
        if(root==null)
        return 0;
        return 1+Math.max(hieght(root.left),hieght(root.right) );
    }
}