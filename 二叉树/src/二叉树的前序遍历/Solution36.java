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

    //声明辅助列表，用于返回前序遍历顺序值
    private List<Integer> recursionRes = new ArrayList<>();

    public List<Integer> preorderTraversalByIteration(TreeNode root) {
        //使用深度优先搜索遍历（DFS）- 迭代解法

        //声明辅助列表，用于返回前序遍历顺序值
        List<Integer> iterationRes = new ArrayList<>();

        //判空
        if (null == root) {
            return iterationRes;
        }

        //声明辅助栈，用于存储树节点
        Stack<TreeNode> stack = new Stack<>();
        //声明当前节点
        TreeNode currNode = root;

        //深度遍历
        while (null != currNode || !stack.isEmpty()) {
            while (null != currNode) {
                stack.push(currNode);
                //前序
                iterationRes.add(currNode.val);
                currNode = currNode.left;
            }
            currNode = stack.pop();
            currNode = currNode.right;
        }

        //返回结果
        return iterationRes;
    }

    public List<Integer> preorderTraversalByRecursion(TreeNode root) {
        //使用深度优先搜索遍历（DFS）- 递归解法

        dfs(root);

        return this.recursionRes;
    }
    private void dfs(TreeNode root) {

        //判空
        if (null == root) {
            return;
        }

        //深度遍历
        //前序
        this.recursionRes.add(root.val);
        dfs(root.left);
        dfs(root.right);

    }

}
