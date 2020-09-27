package 二叉树的最大深度;

/**
 * 给定一个二叉树，找出其最大深度。
 * 二叉树的深度为根节点到最远叶子节点的最长路径上的节点数。
 * 说明: 叶子节点是指没有子节点的节点。
 *
 * 示例：
 * 给定二叉树 [3,9,20,null,null,15,7]，
 *
 *     3
 *    / \
 *   9  20
 *   /  \
 *  15   7
 * 返回它的最大深度 3 。
 *
 * Created by Garden on 2020/9/27.
 */
public class Solution40 {

    private int maxDepth;

    public int maxDepthByDown2Top(TreeNode root) {
        //使用自底向上的递归方式
        if (null == root) {
            return 0;
        }
        int leftDepth = maxDepthByDown2Top(root.left);
        int rightDepth = maxDepthByDown2Top(root.right);
        return Math.max(leftDepth,rightDepth) + 1;
    }

    public int maxDepth(TreeNode root){
        //使用自顶向上的递归方式
        maxDepthByTop2Down(root,1);
        return this.maxDepth;
    }

    public void maxDepthByTop2Down(TreeNode treeNode,int depth) {
        if (null == treeNode) {
            return;
        }
        //碰到叶子节点时，计算最大深度
        if (null == treeNode.left && null == treeNode.right) {
            this.maxDepth = Math.max(this.maxDepth,depth);
        }
        maxDepthByTop2Down(treeNode.left,depth + 1);
        maxDepthByTop2Down(treeNode.right, depth + 1);
    }

}
