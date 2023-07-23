package 接雨水;

/**
 * 给定 n 个非负整数表示每个宽度为 1 的柱子的高度图，计算按此排列的柱子，下雨之后能接多少雨水。
 * <p>
 * 示例1：
 * 输入：height = [0,1,0,2,1,0,1,3,2,1,2,1]
 * 输出：6
 * 解释：上面是由数组 [0,1,0,2,1,0,1,3,2,1,2,1] 表示的高度图，在这种情况下，可以接 6 个单位的雨水（蓝色部分表示雨水）。
 * <p>
 * 示例2：
 * 输入：height = [4,2,0,3,2,5]
 * 输出：9
 * <p>
 * 提示：
 * n == height.length
 * 1 <= n <= 2 * 104
 * 0 <= height[i] <= 105
 *
 * @author Garden
 * @date: 2023/7/23 17:49
 */
public class Solution236 {

    public int trap(int[] height) {
        int n = height.length;
        int ans = 0;
        // 查找最高柱子
        int max = 0, maxIndex = 0;
        for (int i = 0; i < n; i++) {
            int e = height[i];
            if (e > max) {
                max = e;
                maxIndex = i;
            }
        }
        // 遍历最高柱子左侧，若当前柱子比左侧最高柱子高则替换，否则则计算累计雨水数，当前雨水数=左侧最高柱子-当前柱子
        int leftMax = 0, leftIndex = 0;
        while (leftIndex < maxIndex) {
            int left = height[leftIndex];
            if (left > leftMax) {
                leftMax = left;
            } else {
                ans += leftMax - left;
            }
            leftIndex++;
        }
        // 遍历最高柱子右侧，若当前柱子比右侧最高柱子高则替换，否则则计算累计雨水数，当前雨水数=右侧最高柱子-当前柱子
        int rightMax = 0, rightIndex = n - 1;
        while (rightIndex > maxIndex) {
            int right = height[rightIndex];
            if (right > rightMax) {
                rightMax = right;
            } else {
                ans += rightMax - right;
            }
            rightIndex--;
        }
        return ans;
    }

}
