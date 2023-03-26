package 剑指OfferII052展平二叉搜索树;

/**
 * 给你一棵二叉搜索树，请 按中序遍历 将其重新排列为一棵递增顺序搜索树，使树中最左边的节点成为树的根节点，并且每个节点没有左子节点，只有一个右子节点。
 *
 * 示例1：
 * 输入：root = [5,3,6,2,4,null,8,1,null,null,null,7,9]
 * 输出：[1,null,2,null,3,null,4,null,5,null,6,null,7,null,8,null,9]
 *
 * 示例2：
 * 输入：root = [5,1,7]
 * 输出：[1,null,5,null,7]
 *
 * 提示：
 * 树中节点数的取值范围是 [1, 100]
 * 0 <= Node.val <= 1000
 *
 *
 *
 * @author Garden
 * @date: 2023/3/26 14:49
 */
public class Solution116 {

    private TreeNode lastNode;

    public TreeNode increasingBST(TreeNode root) {
        TreeNode resNode = new TreeNode(-1);
        lastNode = resNode;
        dfs(root);
        return resNode.right;
    }

    private void dfs(TreeNode root) {
        if (null == root) {
            return;
        }
        // 递归左子树
        dfs(root.left);
        // 访问当前节点，将当前节点作为上一父级节点的右节点，设置当前节点左节点为空并将当前节点更新为上一父级节点
        lastNode.right = root;
        root.left = null;
        lastNode = lastNode.right;
        // 递归右子树
        dfs(root.right);
    }

}
