package 找到所有数组中消失的数字;

import java.util.*;

/**
 * 给你一个含 n 个整数的数组 nums ，其中 nums[i] 在区间 [1, n] 内。请你找出所有在 [1, n] 范围内但没有出现在 nums 中的数字，并以数组的形式返回结果。
 * <p>
 * 示例1：
 * 输入：nums = [4,3,2,7,8,2,3,1]
 * 输出：[5,6]
 * <p>
 * 示例2：
 * 输入：nums = [1,1]
 * 输出：[2]
 * <p>
 * 提示：
 * <p>
 * n == nums.length
 * 1 <= n <= 105
 * 1 <= nums[i] <= n
 * <p>
 * 进阶：你能在不使用额外空间且时间复杂度为 O(n) 的情况下解决这个问题吗? 你可以假定返回的数组不算在额外空间内。
 *
 * 解题思路：借助哈希数组，由于数组元素取值于区间[1, n]，可遍历数组，将元素作为哈希数组的下标，最后遍历区间数组，若区间数组元素再哈希数组中值为false，则该元素为消失元素
 *
 * @author Garden
 * @date: 2023/2/16 21:19
 */
public class Solution84 {

    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> disappearedNumbers = new ArrayList<>();
        int n = nums.length;
        // 借助哈希数组
        boolean[] hashArr = new boolean[n + 1];
        for (int i = 0; i < n; i++) {
            hashArr[nums[i]] = true;
        }
        for (int i = 1; i <= n; i++) {
            if (!hashArr[i]) {
                disappearedNumbers.add(i);
            }
        }
        return disappearedNumbers;
    }

    public static void main(String[] args) {
        Solution84 solution84 = new Solution84();
        List<Integer> l1 = solution84.findDisappearedNumbers(new int[]{4, 3, 2, 7, 8, 2, 3, 1});
        List<Integer> l2 = solution84.findDisappearedNumbers(new int[]{1, 1});
        System.out.println("示例1：");
        l1.forEach(i -> {
            System.out.println(i + " ");
        });
        System.out.println("示例2：");
        l2.forEach(i -> {
            System.out.println(i + " ");
        });
    }

}
