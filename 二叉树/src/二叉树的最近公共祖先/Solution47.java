package 二叉树的最近公共祖先;

/**
 * 给定一个二叉树, 找到该树中两个指定节点的最近公共祖先。
 * 百度百科中最近公共祖先的定义为：“对于有根树 T 的两个结点 p、q，最近公共祖先表示为一个结点 x，满足 x 是 p、q 的祖先且 x 的深度尽可能大（一个节点也可以是它自己的祖先）。”
 * 例如，给定如下二叉树:  root = [3,5,1,6,2,0,8,null,null,7,4]
 *
 * 示例1：
 * 输入: root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
 * 输出: 3
 * 解释: 节点 5 和节点 1 的最近公共祖先是节点 3。
 *
 * 示例2；
 * 输入: root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 4
 * 输出: 5
 * 解释: 节点 5 和节点 4 的最近公共祖先是节点 5。因为根据定义最近公共祖先节点可以为节点本身。
 *
 * 说明：
 * 所有节点的值都是唯一的。
 * p、q 为不同节点且均存在于给定的二叉树中。
 *
 * Created by Garden on 2020/10/10.
 */
public class Solution47 {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        //越过叶子节点，返回null
        if (null == root) {
            return null;
        }
        //寻找到p或q,直接返回
        if(root == p || root == q) {
            return root;
        }
        //左右子树递归
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        //左右子树都为空，则root左右子树都不包含p或q
        if(left == null && right == null) {
            return null;
        }
        //若左子树为空，右子树不为空，则root右子树包含p或q，p或q可能为右子树根节点，也可能是右子树的左右子树节点，故直接返回右子树right
        if(left == null) {
            return right;
        }
        //若右子树为空，左子树不为空，则root左子树包含p或q，p或q可能为左子树根节点，也可能是左子树的左右子树节点，故直接返回左子树left
        if(right == null) {
            return left;
        }
        //若左右子树都不为空，则root两侧分别包含p或q，直接返回root
        return root;
    }

}
