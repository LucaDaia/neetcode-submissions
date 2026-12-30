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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> preOrdList = new ArrayList<>();
        preDfs(root, preOrdList);

        return preOrdList;
    }

    public void preDfs(TreeNode root, List<Integer> preOrdList) {
        if(root == null) {
            return;
        }

        preOrdList.add(root.val);
        preDfs(root.left, preOrdList);
        preDfs(root.right, preOrdList);
    }
}