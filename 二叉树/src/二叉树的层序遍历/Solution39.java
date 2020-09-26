package 二叉树的层序遍历;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Created by Garden on 2020-09-26 22:17
 *
 * 示例：
 * 二叉树：[3,9,20,null,null,15,7],
 *     3
 *    / \
 *   9  20
 *     /  \
 *    15   7
 * 返回其层次遍历结果：
 * [
 *   [3],
 *   [9,20],
 *   [15,7]
 * ]
 */
public class Solution39 {

    public List<List<Integer>> levelOrder(TreeNode root) {
        //使用广度优先搜索遍历（BFS）

        //声明结果返回数组
        List<List<Integer>> res = new ArrayList<>();

        //判空
        if (null == root) {
            return res;
        }

        //声明队列，根节点入队
        Queue<TreeNode> queue = new LinkedList<TreeNode>();
        queue.offer(root);

        //遍历
        while (!queue.isEmpty()) {
            List<Integer> levelRes = new ArrayList<>();
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                TreeNode treeNode = queue.poll();
                levelRes.add(treeNode.val);
                //左右节点入队
                if (null != treeNode.left) {
                    queue.offer(treeNode.left);
                }
                if (null != treeNode.right) {
                    queue.offer(treeNode.right);
                }
            }
            res.add(levelRes);
        }

        //返回
        return res;
    }

}
