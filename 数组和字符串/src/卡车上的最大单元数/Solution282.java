package 卡车上的最大单元数;

import java.util.PriorityQueue;
import java.util.Queue;

/**
 *
 * 请你将一些箱子装在 一辆卡车 上。给你一个二维数组 boxTypes ，其中 boxTypes[i] = [numberOfBoxesi, numberOfUnitsPerBoxi] ：
 *
 * numberOfBoxesi 是类型 i 的箱子的数量。
 * numberOfUnitsPerBoxi 是类型 i 每个箱子可以装载的单元数量。
 * 整数 truckSize 表示卡车上可以装载 箱子 的 最大数量 。只要箱子数量不超过 truckSize ，你就可以选择任意箱子装到卡车上。
 *
 * 返回卡车可以装载 单元 的 最大 总数。
 *
 * 示例1：
 * 输入：boxTypes = [[1,3],[2,2],[3,1]], truckSize = 4
 * 输出：8
 * 解释：箱子的情况如下：
 * - 1 个第一类的箱子，里面含 3 个单元。
 * - 2 个第二类的箱子，每个里面含 2 个单元。
 * - 3 个第三类的箱子，每个里面含 1 个单元。
 * 可以选择第一类和第二类的所有箱子，以及第三类的一个箱子。
 * 单元总数 = (1 * 3) + (2 * 2) + (1 * 1) = 8
 *
 * 示例2：
 * 输入：boxTypes = [[5,10],[2,5],[4,7],[3,9]], truckSize = 10
 * 输出：9
 *
 * 提示：
 * 1 <= boxTypes.length <= 1000
 * 1 <= numberOfBoxesi, numberOfUnitsPerBoxi <= 1000
 * 1 <= truckSize <= 106
 *
 * @author Garden
 * @date: 2023/9/25 09:45
 */
public class Solution282 {

    public int maximumUnits(int[][] boxTypes, int truckSize) {
        int ans = 0;
        Queue<int[]> queue = new PriorityQueue<>((a, b) -> b[1] - a[1]);
        for (int i = 0; i < boxTypes.length; i++) {
            queue.offer(boxTypes[i]);
        }
        while (!queue.isEmpty()) {
            int[] arr = queue.poll();
            if (truckSize >= arr[0]) {
                ans += arr[0] * arr[1];
                truckSize -= arr[0];
            } else {
                ans += truckSize * arr[1];
                break;
            }
        }
        return ans;
    }

}
