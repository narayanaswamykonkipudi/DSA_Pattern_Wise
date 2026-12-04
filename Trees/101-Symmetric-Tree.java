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
   public void inorder_left(TreeNode root,List<Integer> l){
        if(root==null){l.add(-1); return;}
        inorder_left(root.left,l);
        inorder_left(root.right,l);
        l.add(root.val);
   }
   public void inorder_right(TreeNode root,List<Integer> r){
        if(root==null){r.add(-1); return;}
        inorder_right(root.right,r);
        inorder_right(root.left,r);
        r.add(root.val);
   }
    public boolean isSymmetric(TreeNode root) {
        ArrayList<Integer> l = new ArrayList<>();
        ArrayList<Integer> r = new ArrayList<>();
        inorder_left(root.left,l);
        inorder_right(root.right,r);
        // System.out.println(l);
        // System.out.println(r);
        if(l.size()!=r.size()) return false;
        for(int i=0;i<l.size();i++){
            if(l.get(i)!=r.get(i)){return false;}
        }
        return true;
    }
}