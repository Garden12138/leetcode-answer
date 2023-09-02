package 矩阵中的幸运数;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * 给你一个 m * n 的矩阵，矩阵中的数字 各不相同 。请你按 任意 顺序返回矩阵中的所有幸运数。
 *
 * 幸运数 是指矩阵中满足同时下列两个条件的元素：
 *
 * 在同一行的所有元素中最小
 * 在同一列的所有元素中最大
 *
 * 示例1：
 * 输入：matrix = [[3,7,8],[9,11,13],[15,16,17]]
 * 输出：[15]
 * 解释：15 是唯一的幸运数，因为它是其所在行中的最小值，也是所在列中的最大值。
 *
 * 示例2：
 * 输入：matrix = [[1,10,4,2],[9,3,8,7],[15,16,17,12]]
 * 输出：[12]
 * 解释：12 是唯一的幸运数，因为它是其所在行中的最小值，也是所在列中的最大值。
 *
 * 示例3：
 * 输入：matrix = [[7,8],[1,2]]
 * 输出：[7]
 * 解释：7是唯一的幸运数字，因为它是行中的最小值，列中的最大值。
 *
 * 提示：
 * m == mat.length
 * n == mat[i].length
 * 1 <= n, m <= 50
 * 1 <= matrix[i][j] <= 10^5
 * 矩阵中的所有元素都是不同的
 *
 * @author Garden
 * @date: 2023/9/2 21:36
 */
public class Solution277 {

    public List<Integer> luckyNumbers (int[][] matrix) {
        List<Integer> ans = new ArrayList<>();
        int m = matrix.length, n = matrix[0].length;
        int[] tmp = new int[m];
        for (int i = 0; i < m; i++) {
            int min = 100001, index = -1;
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] < min) {
                    min = matrix[i][j];
                    index = j;
                }
                tmp[i] = index;
            }
        }
        for (int i = 0; i < tmp.length; i++) {
            int max = 0, index = -1;
            for (int j = 0; j < m; j++) {
                if (matrix[j][tmp[i]] > max) {
                    max = matrix[j][tmp[i]];
                    index = j;
                }
            }
            if (i == index) {
                ans.add(matrix[i][tmp[i]]);
            }
        }
        return ans;
    }

}
