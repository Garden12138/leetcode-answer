package 包含每个查询的最小区间;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 *
 * 给你一个二维整数数组 intervals ，其中 intervals[i] = [lefti, righti] 表示第 i 个区间开始于 lefti 、结束于 righti（包含两侧取值，闭区间）。区间的 长度 定义为区间中包含的整数数目，更正式地表达是 righti - lefti + 1 。
 *
 * 再给你一个整数数组 queries 。第 j 个查询的答案是满足 lefti <= queries[j] <= righti 的 长度最小区间 i 的长度 。如果不存在这样的区间，那么答案是 -1 。
 *
 * 以数组形式返回对应查询的所有答案。
 *
 * 示例1：
 * 输入：intervals = [[1,4],[2,4],[3,6],[4,4]], queries = [2,3,4,5]
 * 输出：[3,3,1,4]
 * 解释：查询处理如下：
 * - Query = 2 ：区间 [2,4] 是包含 2 的最小区间，答案为 4 - 2 + 1 = 3 。
 * - Query = 3 ：区间 [2,4] 是包含 3 的最小区间，答案为 4 - 2 + 1 = 3 。
 * - Query = 4 ：区间 [4,4] 是包含 4 的最小区间，答案为 4 - 4 + 1 = 1 。
 * - Query = 5 ：区间 [3,6] 是包含 5 的最小区间，答案为 6 - 3 + 1 = 4 。
 *
 * 示例2：
 * 输入：intervals = [[2,3],[2,5],[1,8],[20,25]], queries = [2,19,5,22]
 * 输出：[2,-1,4,6]
 * 解释：查询处理如下：
 * - Query = 2 ：区间 [2,3] 是包含 2 的最小区间，答案为 3 - 2 + 1 = 2 。
 * - Query = 19：不存在包含 19 的区间，答案为 -1 。
 * - Query = 5 ：区间 [2,5] 是包含 5 的最小区间，答案为 5 - 2 + 1 = 4 。
 * - Query = 22：区间 [20,25] 是包含 22 的最小区间，答案为 25 - 20 + 1 = 6 。
 *
 * 提示：
 * 1 <= intervals.length <= 105
 * 1 <= queries.length <= 105
 * intervals[i].length == 2
 * 1 <= lefti <= righti <= 107
 * 1 <= queries[j] <= 107
 *
 *
 */
public class Solution231 {

    public int[] minInterval(int[][] intervals, int[] queries) {
        int n = intervals.length, m = queries.length;
        // 升序排序区间（区间左端点）
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        // 使用二维数组辅助记录查找数并升序排序
        int[][] qs = new int[m][2];
        for (int i = 0; i < m; i++) {
            qs[i] = new int[]{queries[i], i};
        }
        Arrays.sort(qs, (a, b) -> a[0] - b[0]);
        // 定义结果数组
        int[] ans = new int[m];
        Arrays.fill(ans, -1);
        // 定义优先队列，元素为int[],[0]为入队区间长度，[1]为区间右端点
        PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        // 定义遍历区间的指针index
        int index = 0;
        // 遍历查找数
        for (int[] q : qs) {
            // 当指针index未遍历完区间且区间左端点小于等于查找数，则将区间长度以及区间右端点入列，指针index下移
            while (index < n && intervals[index][0] <= q[0]) {
                int a = intervals[index][0], b = intervals[index][1];
                queue.offer(new int[]{b - a + 1, b});
                index++;
            }
            // 当队头的区间右端点小于查找数时，出队
            while (!queue.isEmpty() && queue.peek()[1] < q[0]) {
                queue.poll();
            }
            // 当队列不为空，对头则为包含的最小区间值
            if (!queue.isEmpty()) {
                ans[q[1]] = queue.peek()[0];
            }
        }
        return ans;
    }

}
