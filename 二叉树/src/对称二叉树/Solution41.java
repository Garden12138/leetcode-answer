package 对称二叉树;

/**
 * 给定一个二叉树，检查它是否是镜像对称的。
 *
 * 例如，二叉树 [1,2,2,3,4,4,3] 是对称的。
 *     1
 *    / \
 *   2   2
 *  / \ / \
 * 3  4 4  3
 *
 * 但是下面这个 [1,2,2,null,3,null,3] 则不是镜像对称的:
 *     1
 *    / \
 *   2   2
 *   \   \
 *   3    3
 *
 * Created by Garden on 2020/9/28.
 */
public class Solution41 {

    public boolean isSymmetric(TreeNode root) {
        //使用自底向上的递归方式
        //将对称二叉树看成两个二叉树的对称

        return isMirror(root,root);
    }

    public boolean isMirror(TreeNode tree1,TreeNode tree2){
        //判空
        if (null == tree1 && null == tree2) {
            return true;
        }
        if (null == tree1 || null == tree2) {
            return false;
        }
        //递归
        return tree1.val == tree2.val && isMirror(tree1.left,tree2.right) && isMirror(tree1.right,tree2.left);
    }

}
