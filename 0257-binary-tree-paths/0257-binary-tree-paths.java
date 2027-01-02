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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> al= new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        helper(root, al, sb);
        return al;
    }

    public void helper(TreeNode root, List<String> al, StringBuilder sb){
        if(root==null) return;
        int len= sb.length();
        if (len>0) {
            sb.append("->");
        }
        sb.append(root.val);
        if(root.left==null && root.right==null){
            al.add(sb.toString());
        }
        else{
            helper(root.left, al, sb);
            helper(root.right, al, sb);
        }
        sb.setLength(len);
    }
}