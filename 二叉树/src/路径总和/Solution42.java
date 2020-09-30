package 路径总和;

/**
 * 给定一个二叉树和一个目标和，判断该树中是否存在根节点到叶子节点的路径，这条路径上所有节点值相加等于目标和。
 * 说明: 叶子节点是指没有子节点的节点
 *
 * 示例:
 * 给定如下二叉树，以及目标和 sum = 22
 *               5
 *              / \
               4   8
              /   / \
             11  13  4
            /  \      \
           7    2      1
 * 返回 true, 因为存在目标和为 22 的根节点到叶子节点的路径 5->4->11->2
 *
 * Created by Garden on 2020/9/30.
 */
public class Solution42 {

    private boolean hasPath = false;

    public boolean hasPathSum(TreeNode root, int sum) {
        //使用自顶向下的递归方式
        top2Down(root,0,sum);
        return this.hasPath;
    }

    public void top2Down(TreeNode treeNode, int sum, int target) {
        //判空
        if (null == treeNode) {
            return;
        }

        //累加当前路径节点值
        sum += treeNode.val;
        //若为叶子节点则判断累加值是否等于目标值
        if (null == treeNode.left && null == treeNode.right) {
            if (sum == target) {
                this.hasPath = true;
            }
        }

        //递归
        top2Down(treeNode.left, sum, target);
        top2Down(treeNode.right, sum, target);
    }

}
