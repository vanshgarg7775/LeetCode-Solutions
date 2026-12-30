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
    //phle depth nikalo 
    // store it in map
    // then max depth ka lca krdo 

    HashMap<Integer,Integer> map = new HashMap<>();
    int maxd = 0;
    boolean flag = true;
    public TreeNode subtreeWithAllDeepest(TreeNode root) {

        
        if(root==null)
        return null;
        //LCA ISI MAI LIKH RA HOON

        if(flag)
        {
            maxdepth(root,0);
            flag=false;
        }

        if(map.get(root.val)==maxd)
        return root;

        TreeNode left = subtreeWithAllDeepest(root.left);
        TreeNode right = subtreeWithAllDeepest(root.right);

        if(left!=null&&right!=null)
        return root;

        if(left!=null)
        return left;
        else return right;
        
    }
    public void maxdepth(TreeNode root,int d)
    {
        if(root==null)
        return;
        map.put(root.val,d);
        maxd = Math.max(maxd,d);
        maxdepth(root.left,d+1);
        maxdepth(root.right,d+1);
    }
}