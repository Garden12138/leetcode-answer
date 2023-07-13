package 下降路径最小和;

/**
 *
 * 给你一个 n x n 的 方形 整数数组 matrix ，请你找出并返回通过 matrix 的下降路径 的 最小和 。
 *
 * 下降路径 可以从第一行中的任何元素开始，并从每一行中选择一个元素。在下一行选择的元素和当前行所选元素最多相隔一列（即位于正下方或者沿对角线向左或者向右的第一个元素）。具体来说，位置 (row, col) 的下一个元素应当是 (row + 1, col - 1)、(row + 1, col) 或者 (row + 1, col + 1)
 *
 * 示例1：
 * 输入：matrix = [[2,1,3],[6,5,4],[7,8,9]]
 * 输出：13
 * 解释：如图所示，为和最小的两条下降路径
 *
 * 示例2：
 * 输入：matrix = [[-19,57],[-40,-5]]
 * 输出：-59
 * 解释：如图所示，为和最小的下降路径
 *
 * 提示：
 * n == matrix.length == matrix[i].length
 * 1 <= n <= 100
 * -100 <= matrix[i][j] <= 100
 *
 *
 *
 * @author Garden
 * @date: 2023/7/13 20:01
 */
public class Solution226 {

    public int minFallingPathSum(int[][] matrix) {
        // 动态规划，设置f[i][j]为起始行数到i-j的下降路径最小和，方程式f[i][j] = matrix[i][j] + Min(f[i - 1][j], f[i - 1][j - 1], f[i - 1][j + 1])
        int n = matrix.length;
        int f[][] = new int[n][n];
        // 起始行初始化
        for (int j = 0; j < n; j++) {
            f[0][j] = matrix[0][j];
        }
        // 从i=1行开始计算下降路径最小和
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j == 0) {
                    f[i][j] = matrix[i][j] + Math.min(f[i - 1][j + 1], f[i - 1][j]);
                } else if (j == n -1) {
                    f[i][j] = matrix[i][j] + Math.min(f[i - 1][j - 1], f[i - 1][j]);
                } else {
                    f[i][j] = matrix[i][j] + Math.min(Math.min(f[i - 1][j - 1], f[i - 1][j + 1]), f[i - 1][j]);
                }
            }
        }
        // 最后一行为所有下降路径最小和，取最小值
        int min = f[n - 1][0];
        for (int j = 1; j < n; j++) {
            if (f[n - 1][j] < min) {
                min = f[n - 1][j];
            }
        }
        return min;
    }

}
