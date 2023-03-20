package 二叉搜索树中的搜索;

/**
 * 给定二叉搜索树（BST）的根节点root和一个整数值val。
 *
 * 你需要在 BST 中找到节点值等于val的节点。 返回以该节点为根的子树。 如果节点不存在，则返回null。
 *
 * 示例1：
 * 输入：root = [4,2,7,1,3], val = 2
 * 输出：[2,1,3]
 *
 * 示例2：
 * 输入：root = [4,2,7,1,3], val = 5
 * 输出：[]
 * 数中节点数在[1, 5000]范围内
 * 1 <= Node.val <= 107
 * root是二叉搜索树
 * 1 <= val <= 107
 *
 * @author Garden
 * @date: 2023/3/20 21:06
 */
public class Solution110 {

    public TreeNode searchBST(TreeNode root, int val) {
        // root为空则返回null，rootVal等于val则直接返回，rootVal小于val则迭代右子树，rootVal大于val则迭代左子树
        while(root != null) {
            if(root.val == val) {
                return root;
            }
            root = root.val > val ? root.left : root.right;
        }
        return null;
    }

}
