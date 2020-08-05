package 合并区间;

import java.util.Arrays;

/**
 给出一个区间的集合，请合并所有重叠的区间

 ex:
输入: [[1,3],[2,6],[8,10],[15,18]]
输出: [[1,6],[8,10],[15,18]]
解释: 区间 [1,3] 和 [2,6] 重叠, 将它们合并为 [1,6]
 */
class Solution1 {
    public int[][] merge(int[][] intervals) {
        // 以区间左边界进行升序排序，排除前一区间左边界大于后一区间左边的三种重叠区间情况
        // 将问题的关注点集中在前一区间的右边界与后一区间的左边界的大小关系
        Arrays.sort(intervals, (v1, v2) -> v1[0] - v2[0]);
        // 声明结果数组，放置前一区间
        int[][] res = new int[intervals.length][2];
        int idx = -1;
        for (int[] interval: intervals) {
            // 如果结果数组是空的，或者当前区间的起始位置 > 结果数组中最后区间的终止位置，
            // 则不合并，直接将当前区间加入结果数组。
            if (idx == -1 || interval[0] > res[idx][1]) {
                res[++idx] = interval;
            } else {
                // 反之将当前区间合并至结果数组的最后区间
                res[idx][1] = Math.max(res[idx][1], interval[1]);
            }
        }
        return Arrays.copyOf(res, idx + 1);
    }
}