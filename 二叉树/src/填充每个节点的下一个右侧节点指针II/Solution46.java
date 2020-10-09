package 填充每个节点的下一个右侧节点指针II;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Created by Garden on 2020-10-08 20:52
 */
public class Solution46 {

    public Node connect(Node root) {
        //使用广度优先搜索遍历（BFS）

        //判空
        if (null == root) {
            return root;
        }

        //声明辅助队列，存储遍历层序节点
        Queue<Node> queue = new LinkedList<>();
        //初始化，根节点入队
        queue.offer(root);

        //遍历
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                Node currNode = queue.poll();
                if (i == levelSize - 1) {
                    currNode.next = null;
                }else {
                    currNode.next = queue.peek();
                }
                //子节点入队
                if (null != currNode.left) {
                    queue.offer(currNode.left);
                }
                if (null != currNode.right) {
                    queue.offer(currNode.right);
                }
            }
        }

        return root;
    }

}
