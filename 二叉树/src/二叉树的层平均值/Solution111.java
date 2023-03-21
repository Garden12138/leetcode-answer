package 二叉树的层平均值;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * 给定一个非空二叉树的根节点root, 以数组的形式返回每一层节点的平均值。与实际答案相差10-5 以内的答案可以被接受。
 *
 * 示例1：
 * 输入：root = [3,9,20,null,null,15,7]
 * 输出：[3.00000,14.50000,11.00000]
 * 解释：第 0 层的平均值为 3,第 1 层的平均值为 14.5,第 2 层的平均值为 11 。
 * 因此返回 [3, 14.5, 11] 。
 *
 * 示例2：
 * 输入：root = [3,9,20,15,7]
 * 输出：[3.00000,14.50000,11.00000]
 *
 * 提示：
 * 树中节点数量在[1, 104] 范围内
 * -231<= Node.val <= 231- 1
 *
 * @author Garden
 * @date: 2023/3/21 20:59
 */
public class Solution111 {

    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> averages = new ArrayList<>();
        Deque<TreeNode> nodes = new ArrayDeque<>();
        nodes.addLast(root);
        while (!nodes.isEmpty()) {
            double sum = 0;
            int size = nodes.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = nodes.pollFirst();
                sum += node.val;
                if (node.left != null) {
                    nodes.addLast(node.left);
                }
                if (node.right != null) {
                    nodes.addLast(node.right);
                }
            }
            averages.add(sum / size);
        }
        return averages;
    }

}
