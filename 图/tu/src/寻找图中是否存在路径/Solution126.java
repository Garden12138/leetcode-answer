package 寻找图中是否存在路径;

/**
 * 有一个具有 n 个顶点的 双向 图，其中每个顶点标记从 0 到 n - 1（包含 0 和 n - 1）。图中的边用一个二维整数数组 edges 表示，其中 edges[i] = [ui, vi] 表示顶点 ui 和顶点 vi 之间的双向边。 每个顶点对由 最多一条 边连接，并且没有顶点存在与自身相连的边。
 *
 * 请你确定是否存在从顶点 source 开始，到顶点 destination 结束的 有效路径 。
 *
 * 给你数组 edges 和整数 n、source 和 destination，如果从 source 到 destination 存在 有效路径 ，则返回 true，否则返回 false 。
 *
 * 示例1：
 * 输入：n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
 * 输出：true
 * 解释：存在由顶点 0 到顶点 2 的路径:
 * - 0 → 1 → 2
 * - 0 → 2
 *
 * 示例2：
 * 输入：n = 6, edges = [[0,1],[0,2],[3,5],[5,4],[4,3]], source = 0, destination = 5
 * 输出：false
 * 解释：不存在由顶点 0 到顶点 5 的路径.
 *
 * 提示：
 * 1 <= n <= 2 * 105
 * 0 <= edges.length <= 2 * 105
 * edges[i].length == 2
 * 0 <= ui, vi <= n - 1
 * ui != vi
 * 0 <= source, destination <= n - 1
 * 不存在重复边
 * 不存在指向顶点自身的边
 *
 * @author Garden
 * @date: 2023/4/5 16:02
 */
public class Solution126 {

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        // 初始化并查集（并查集特点：元素值代表顶点起点值，索引值代表顶点值）
        int[] group = new int[n];
        for (int i = 0; i < n; i++) {
            group[i] = i;
        }
        // 现有边的顶点加入并查集
        for (int i = 0; i < edges.length; i++) {
            join(edges[i][0], edges[i][1], group);
        }
        // 判断目标起点和目标重点在并查集中是否存在相同起点
        return find(source, group) == find(destination, group);
    }

    // 查找顶点值的起点值（一直往前递归）
    private int find(int a, int[] group) {
        if (a != group[a]) {
            group[a] = find(group[a], group);
        }
        return group[a];
    }

    // 现有边的顶点加入并查集
    public void join(int a, int b, int[] group) {
        a = find(a, group);
        b = find(b, group);
        group[b] = a;
    }

}
