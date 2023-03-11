package 下一个更大元素I;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/**
 * nums1中数字x的下一个更大元素是指x在nums2中对应位置右侧的第一个比x大的元素。
 * 给你两个没有重复元素的数组nums1和nums2，下标从0开始计数，其中nums1是nums2的子集。
 * 对于每个 0 <= i < nums1.length ，找出满足nums1[i] == nums2[j]的下标j，并且在nums2确定nums2[j]的下一个更大元素。如果不存在下一个更大元素，那么本次查询的答案是-1。
 * 返回一个长度为nums1.length的数组ans作为答案，满足ans[i]是如上所述的 下一个更大元素
 * <p>
 * 示例1：
 * 输入：nums1 = [4,1,2], nums2 = [1,3,4,2].
 * 输出：[-1,3,-1]
 * 解释：nums1 中每个值的下一个更大元素如下所述：
 * - 4 ，用加粗斜体标识，nums2 = [1,3,4,2]。不存在下一个更大元素，所以答案是 -1 。
 * - 1 ，用加粗斜体标识，nums2 = [1,3,4,2]。下一个更大元素是 3 。
 * - 2 ，用加粗斜体标识，nums2 = [1,3,4,2]。不存在下一个更大元素，所以答案是 -1 。
 * <p>
 * 示例2：
 * 输入：nums1 = [2,4], nums2 = [1,2,3,4].
 * 输出：[3,-1]
 * 解释：nums1 中每个值的下一个更大元素如下所述：
 * - 2 ，用加粗斜体标识，nums2 = [1,2,3,4]。下一个更大元素是 3 。
 * - 4 ，用加粗斜体标识，nums2 = [1,2,3,4]。不存在下一个更大元素，所以答案是 -1
 * <p>
 * 提示：
 * 1 <= nums1.length <= nums2.length <= 1000
 * 0 <= nums1[i], nums2[i] <= 104
 * nums1和nums2中所有整数互不相同
 * nums1中的所有整数同样出现在 nums2 中
 * <p>
 * 进阶：你可以设计一个时间复杂度为 O(nums1.length + nums2.length) 的解决方案吗？
 *
 * @author Garden
 * @date: 2023/3/11 15:56
 */
public class Solution102 {

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        // 查找num2每个元素的下一个最大元素
        Stack<Integer> stack = new Stack<>();
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = nums2.length - 1; i >= 0; i--) {
            int num = nums2[i];
            while (!stack.isEmpty() && num >= stack.peek()) {
                stack.pop();
            }
            map.put(num, stack.isEmpty() ? -1 : stack.peek());
            stack.push(num);
        }
        // 遍历num1，查找其在num2中下一个最大元素
        int[] ans = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            ans[i] = map.get(nums1[i]);
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution102 solution102 = new Solution102();
        System.out.println("示例1：" + solution102.nextGreaterElement(new int[]{4, 1, 2}, new int[]{1, 3, 4, 2}));
        System.out.println("示例1：" + solution102.nextGreaterElement(new int[]{2, 4}, new int[]{1, 2, 3, 4}));
    }

}
