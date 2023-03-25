package 剑指Offer27二叉树的镜像;

/**
 * 请完成一个函数，输入一个二叉树，该函数输出它的镜像。
 *
 * 例如输入：
 * 4
 *
 *    /   \
 *
 *   2     7
 *
 *  / \   / \
 *
 * 1   3 6   9
 *
 * 镜像输出：
 * 4
 *
 *    /   \
 *
 *   7     2
 *
 *  / \   / \
 *
 * 9   6 3   1
 *
 * 示例1：
 * 输入：root = [4,2,7,1,3,6,9]
 * 输出：[4,7,2,9,6,3,1]
 *
 * 限制：
 * 0 <= 节点个数 <= 1000
 *
 * 注意：本题与主站 226 题相同：https://leetcode-cn.com/problems/invert-binary-tree/
 *
 * @author Garden
 * @date: 2023/3/25 15:55
 */
public class Solution115 {

    public TreeNode mirrorTree(TreeNode root) {
        if (null == root) {
            return null;
        }
        // 交换左右子节点
        TreeNode tmpNode = root.left;
        root.left = root.right;
        root.right = tmpNode;
        if (null != root.left) {
            mirrorTree(root.left);
        }
        if (null != root.right) {
            mirrorTree(root.right);
        }
        return root;
    }

}
