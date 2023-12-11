package 统计有序矩阵中的负数;

/**
 *
 * 给你一个 m * n 的矩阵 grid，矩阵中的元素无论是按行还是按列，都以非递增顺序排列。 请你统计并返回 grid 中 负数 的数目。
 *
 * 示例1：
 * 输入：grid = [[4,3,2,-1],[3,2,1,-1],[1,1,-1,-2],[-1,-1,-2,-3]]
 * 输出：8
 * 解释：矩阵中共有 8 个负数。
 *
 * 示例2：
 * 输入：grid = [[3,2],[1,0]]
 * 输出：0
 *
 * 提示：
 * m == grid.length
 * n == grid[i].length
 * 1 <= m, n <= 100
 * -100 <= grid[i][j] <= 100
 *
 * 进阶：你可以设计一个时间复杂度为 O(n + m) 的解决方案吗？
 *
 * @author Garden
 * @date: 2023/12/11 14:26
 */
public class Solution359 {

    public int countNegatives(int[][] grid) {
        int ans = 0, m = grid.length, n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] < 0) {
                    ans += (n - j);
                    break;
                }
            }
        }
        return ans;
    }

}
