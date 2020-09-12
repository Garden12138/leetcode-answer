package 二叉树的中序遍历;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * 给定一个二叉树，返回它的中序 遍历。
 *
 * 示例：
 * 输入: [1,null,2,3]
 *    1
 *     \
 *      2
 *     /
 *    3
 *
 * 输出: [1,3,2]
 *
 * Created by Garden on 2020-09-12 21:19
 */
public class Solution31 {

    public List<Integer> inorderTraversal(TreeNode root) {
        //使用深度优先搜索遍历
        //使用显示栈stack以及while循环模拟实现递归

        //声明结果集
        List<Integer> res = new ArrayList<>();
        //声明显示栈辅助实现DFS
        Stack<TreeNode> stack = new Stack<>();
        //声明当前节点
        TreeNode curNode = root;

        //模拟递归
        while (null != curNode || !stack.isEmpty()) {
            while (null != curNode) {
                stack.push(curNode);
                curNode = curNode.left;
            }
            curNode = stack.pop();
            res.add(curNode.val);
            curNode = curNode.right;
        }
        return res;
    }

}
