package 二叉树的后序遍历;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * 给定一个二叉树，返回它的 后序 遍历。
 * <p>
 * 示例：
 * 输入: [1,null,2,3]
 * 1
 * \
 * 2
 * /
 * 3
 * <p>
 * 输出: [3,2,1]
 * <p>
 * Created by Garden on 2020/9/22.
 */
public class Solution38 {

    //声明辅助列表，用于返回中序遍历顺序值
    private List<Integer> recursionRes = new ArrayList<>();

    public List<Integer> postorderTraversalByIteration(TreeNode root) {
        //使用深度优先搜索遍历（DFS）- 迭代解法

        //声明辅助列表，用于返回后序遍历顺序值
        List<Integer> iterationRes = new ArrayList<>();

        //判空
        if (null == root) {
             return iterationRes;
        }

        //声明辅助栈，用于存储树节点
        Stack<TreeNode> stack = new Stack<>();
        //声明当前节点
        TreeNode currNode = root;
        //声明上一个节点，用于排查右节点是否已访问过
        TreeNode lastNode = null;

        while(currNode != null || !stack.isEmpty()) {
            while (currNode != null) {
                stack.push(currNode);
                currNode = currNode.left;
            }
            currNode = stack.peek();
            // 后序
            // 如果右孩子为空或者右孩子已被访问过
            if (currNode.right == null || currNode.right == lastNode){
                iterationRes.add(currNode.val);
                stack.pop();
                lastNode = currNode;
                currNode = null;
            }  else {
                currNode = currNode.right;
            }
        }
        return iterationRes;
    }

    public List<Integer> postorderTraversalByRecursion(TreeNode root) {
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
        dfs(root.right);
        this.recursionRes.add(root.val);
    }

}
