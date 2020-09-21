package 二叉树的前序遍历;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * 给定一个二叉树，返回它的前序遍历。
 *
 * 示例:
 * 输入: [1,null,2,3]
 *    1
 *     \
 *      2
 *     /
 *    3
 *
 * 输出: [1,2,3]
 *
 * Created by Garden on 2020-09-21 22:06
 */
public class Solution36 {

    public List<Integer> preorderTraversal(TreeNode root) {
        //使用深度优先搜索遍历（DFS）

        //声明辅助栈，用于存储树节点
        Stack<TreeNode> stack = new Stack<>();
        //声明辅助列表，用于返回前序遍历顺序值
        List<Integer> res = new ArrayList<>();

        //判空
        if (null == root) {
            return res;
        }
        stack.push(root);

        //遍历
        while (!stack.isEmpty()) {
            TreeNode currNode = stack.pop();
            res.add(currNode.val);
            //栈先进后出，前序序列优先处理左节点，故后进栈
            if (null != currNode.right) {
                stack.push(currNode.right);
            }
            if (null != currNode.left) {
                stack.push(currNode.left);
            }
        }

        //返回结果
        return res;
    }

}
