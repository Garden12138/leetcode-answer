package 克隆图;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * 给你无向 连通 图中一个节点的引用，请你返回该图的 深拷贝（克隆）。
 * 图中的每个节点都包含它的值 val（int） 和其邻居的列表（list[Node]）。
 *
 * class Node {
 * public int val;
 * public List<Node> neighbors;
 * }
 *
 * 示例1：
 * 输入：adjList = [[2,4],[1,3],[2,4],[1,3]]
 * 输出：[[2,4],[1,3],[2,4],[1,3]]
 * 解释：
 * 图中有 4 个节点。
 * 节点 1 的值是 1，它有两个邻居：节点 2 和 4 。
 * 节点 2 的值是 2，它有两个邻居：节点 1 和 3 。
 * 节点 3 的值是 3，它有两个邻居：节点 2 和 4 。
 * 节点 4 的值是 4，它有两个邻居：节点 1 和 3 。
 *
 * 示例2：
 * 输入：adjList = [[]]
 * 输出：[[]]
 * 解释：输入包含一个空列表。该图仅仅只有一个值为 1 的节点，它没有任何邻居。
 *
 * 示例3：
 * 输入：adjList = []
 * 输出：[]
 * 解释：这个图是空的，它不含任何节点。
 *
 * 示例4：
 * 输入：adjList = [[2],[1]]
 * 输出：[[2],[1]]
 *
 * Created by Garden on 2020/9/9.
 */
public class Solution29 {

    /**
     * 已访问节点集合，存储已访问节点
     * key-当前节点，value-克隆节点
     */
    private Map<Node,Node> visitedMap = new HashMap<Node,Node>();

    public Node cloneGraph(Node node) {
        //使用深度优先搜索遍历（DFS）

        //若当前节点为空，则返回克隆为空
        if (null == node) {
            return null;
        }

        //若当前节点存在已访问节点集合，则返回已访问节点的克隆节点
        if (this.visitedMap.containsKey(node)) {
            return this.visitedMap.get(node);
        }

        //创建克隆节点，标记当前节点已访问
        Node cloneNode = new Node(node.val,new ArrayList<>());
        visitedMap.put(node,cloneNode);

        //寻找克隆节点的邻居
        for (Node neighbor : node.neighbors) {
            cloneNode.neighbors.add(cloneGraph(neighbor));
        }

        return cloneNode;
    }

}
