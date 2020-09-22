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

    public List<Integer> postorderTraversal(TreeNode root) {
        //使用深度优先搜索遍历

        //声明辅助栈，用于存储树节点
        Stack<TreeNode> stack = new Stack<>();
        //声明辅助列表，用于返回后序遍历顺序值
        List<Integer> res = new ArrayList<>();

        //声明当前节点
        TreeNode currNode = root;

        while(currNode != null || !stack.isEmpty()) {
            while (currNode != null) {
                stack.push(currNode);
                currNode = currNode.left;
            }
            currNode = stack.pop();
            // 后序遍历
            // 如果没有右孩子或者右孩子被访问过了
            if (currNode.right == null ||
                    (res.size() != 0 && res.get(res.size() - 1).equals(currNode.right.val)) ) {
                res.add(currNode.val);
                currNode = null;
            }  else {
                stack.push(currNode);
                currNode = currNode.right;
            }
        }
        return res;
    }

}
