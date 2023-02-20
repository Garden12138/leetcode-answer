package 多数元素;


/**
 * 给定一个大小为 n 的数组nums ，返回其中的多数元素。多数元素是指在数组中出现次数 大于⌊ n/2 ⌋的元素。
 * 你可以假设数组是非空的，并且给定的数组总是存在多数元素
 * <p>
 * 示例1：
 * 输入：nums = [3,2,3]
 * 输出：3
 * <p>
 * 示例2：
 * 输入：nums = [2,2,1,1,1,2,2]
 * 输出：2
 * <p>
 * 提示：
 * n == nums.length
 * 1 <= n <= 5 * 104
 * -109 <= nums[i] <= 109
 * <p>
 * 进阶：尝试设计时间复杂度为 O(n)、空间复杂度为 O(1) 的算法解决此问题
 *
 * 解题思路：摩尔投票法，默认选择第一个元素，若遇到相同的元素则计数+1，否则计数-1，此时若元素计数为0，则选择当前元素。此方法适用于数组中求众数的场景
 *
 * @author Garden
 * @date: 2023/2/17 21:04
 */
public class Solution85 {

    public int majorityElement(int[] nums) {
        int n = nums.length;
        int num = nums[0];
        int count = 1;
        for (int i = 1; i < n; i++) {
            if (num == nums[i]) {
                count++;
            } else {
                count--;
                if (count == 0) {
                    num = nums[i];
                    count = 1;
                }
            }
        }
        return num;
    }

    public static void main(String[] args) {
        Solution85 solution85 = new Solution85();
        int[] arr1 = new int[]{3, 2, 3};
        System.out.println("示例1:" + solution85.majorityElement(arr1));
        int[] arr2 = new int[]{2, 2, 1, 1, 1, 2, 2};
        System.out.println("示例2:" + solution85.majorityElement(arr2));
    }

}
