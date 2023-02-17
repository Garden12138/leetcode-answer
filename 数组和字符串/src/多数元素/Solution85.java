package 多数元素;

import java.util.HashMap;
import java.util.Map;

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
 * @author Garden
 * @date: 2023/2/17 21:04
 */
public class Solution85 {

    public int majorityElement(int[] nums) {
        int halfCount = nums.length / 2;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int element = nums[i];
            int count = map.getOrDefault(element, 0);
            count++;
            map.put(element, count);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > halfCount) {
                return entry.getKey();
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        Solution85 solution85 = new Solution85();
        int[] arr1 = new int[]{3, 2, 3};
        System.out.println("示例1:" + solution85.majorityElement(arr1));
        int[] arr2 = new int[]{2, 2, 1, 1, 1, 2, 2};
        System.out.println("示例2:" + solution85.majorityElement(arr2));
    }

}
