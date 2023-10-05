package 删除一个元素使数组严格递增;

import java.util.ArrayList;
import java.util.List;

/**
 * 给你一个下标从 0 开始的整数数组 nums ，如果 恰好 删除 一个 元素后，数组 严格递增 ，那么请你返回 true ，否则返回 false 。如果数组本身已经是严格递增的，请你也返回 true 。
 * <p>
 * 数组 nums 是 严格递增 的定义为：对于任意下标的 1 <= i < nums.length 都满足 nums[i - 1] < nums[i] 。
 * <p>
 * 示例1：
 * 输入：nums = [1,2,10,5,7]
 * 输出：true
 * 解释：从 nums 中删除下标 2 处的 10 ，得到 [1,2,5,7] 。
 * [1,2,5,7] 是严格递增的，所以返回 true 。
 * <p>
 * 示例2：
 * 输入：nums = [2,3,1,2]
 * 输出：false
 * 解释：
 * [3,1,2] 是删除下标 0 处元素后得到的结果。
 * [2,1,2] 是删除下标 1 处元素后得到的结果。
 * [2,3,2] 是删除下标 2 处元素后得到的结果。
 * [2,3,1] 是删除下标 3 处元素后得到的结果。
 * 没有任何结果数组是严格递增的，所以返回 false 。
 * <p>
 * 示例3：
 * 输入：nums = [1,1,1]
 * 输出：false
 * 解释：删除任意元素后的结果都是 [1,1] 。
 * [1,1] 不是严格递增的，所以返回 false 。
 * <p>
 * 示例4：
 * 输入：nums = [1,2,3]
 * 输出：true
 * 解释：[1,2,3] 已经是严格递增的，所以返回 true 。
 * <p>
 * 提示：
 * 2 <= nums.length <= 1000
 * 1 <= nums[i] <= 1000
 *
 * @author Garden
 * @date: 2023/10/5 14:08
 */
public class Solution292 {

    public boolean canBeIncreasing(int[] nums) {
        int n = nums.length;
        if (n == 2) {
            return true;
        }
        if (nums[0] >= nums[n - 1]) {
            return isCreasing(0, n - 2, nums) || isCreasing(1, n - 1, nums);
        }
        for (int i = 0; i < n - 1; i++) {
            if (nums[i] >= nums[i + 1]) {
                List<Integer> l1 = newNumList(i, nums);
                List<Integer> l2 = newNumList(i + 1, nums);
                return isCreasing(l1) || isCreasing(l2);
            }
        }
        return true;
    }

    public boolean isCreasing(int begin, int end, int[] nums) {
        for (int i = begin; i < end; i++) {
            if (nums[i] >= nums[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public boolean isCreasing(List<Integer> nums) {
        for (int i = 0; i < nums.size() - 1; i++) {
            if (nums.get(i) >= nums.get(i + 1)) {
                return false;
            }
        }
        return true;
    }

    public List<Integer> newNumList(int excludeIndex, int[] nums) {
        List<Integer> newNumList = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (i != excludeIndex) {
                newNumList.add(nums[i]);
            }
        }
        return newNumList;
    }

    public static void main(String[] args) {
        Solution292 solution292 = new Solution292();
        System.out.println(solution292.canBeIncreasing(new int[]{100, 21, 100}));// true
        System.out.println(solution292.canBeIncreasing(new int[]{2, 3, 1, 2}));// false
        System.out.println(solution292.canBeIncreasing(new int[]{915, 444, 500}));// true
        System.out.println(solution292.canBeIncreasing(new int[]{541, 783, 433, 744}));// false
        System.out.println(solution292.canBeIncreasing(new int[]{1, 2, 10, 5, 7}));// true
        System.out.println(solution292.canBeIncreasing(new int[]{105, 924, 32, 968}));// true
    }

}
