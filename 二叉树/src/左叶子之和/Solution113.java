package 左叶子之和;

/**
 *
 * 给定二叉树的根节点 root ，返回所有左叶子之和。
 *
 * 示例1：
 * 输入: root = [3,9,20,null,null,15,7]
 * 输出: 24
 * 解释: 在这个二叉树中，有两个左叶子，分别是 9 和 15，所以返回 24
 *
 * 示例2：
 * 输入: root = [1]
 * 输出: 0
 *
 * 提示：
 * 节点数在 [1, 1000] 范围内
 * -1000 <= Node.val <= 1000
 *
 * @author Garden
 * @date: 2023/3/23 21:29
 */
public class Solution113 {

    public int sumOfLeftLeaves(TreeNode root) {
        return dfs(root, false);
    }

    private int dfs (TreeNode node, boolean isLeft) {
        if (null == node) {
            return 0;
        }
        int sum = 0;
        // 若当前节点为左节点且为叶子节点，则计算节点值之和
        if (isLeft && null == node.left && null == node.right) {
            sum += node.val;
        }
        // 递归左子树以及右子树，将左子树以及右子树的左叶子节点值之和与当前节点值之和相加
        return sum + dfs(node.left, true) + dfs(node.right, false);
    }

}
