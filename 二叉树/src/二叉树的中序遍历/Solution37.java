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
public class Solution37 {

    //声明辅助列表，用于返回中序遍历顺序值
    private List<Integer> recursionRes = new ArrayList<>();

    public List<Integer> inorderTraversalByIteration(TreeNode root) {
        //使用深度优先搜索遍历（DFS）- 迭代解法

        //声明辅助列表，用于返回中序遍历顺序值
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
                currNode = currNode.left;
            }
            currNode = stack.pop();
            iterationRes.add(currNode.val);
            currNode = currNode.right;
        }

        //返回结果
        return iterationRes;
    }

    public List<Integer> inorderTraversalByRecursion(TreeNode root) {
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
        dfs(root.left);
        this.recursionRes.add(root.val);
        dfs(root.right);
    }

}
