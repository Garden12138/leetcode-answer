package 长度最小的子数组;

/**
 * 给定一个含有 n 个正整数的数组和一个正整数 s ，找出该数组中满足其和 ≥ s 的长度最小的 连续 子数组，并返回其长度。如果不存在符合条件的子数组，返回 0。
 *
 * 示例：
 * 输入：s = 7, nums = [2,3,1,2,4,3]
 * 输出：2
 * 解释：子数组 [4,3] 是该条件下的长度最小的子数组。
 *
 * Created by Garden on 2020/8/19.
 */
public class Solution16 {

    public int minSubArrayLen(int s, int[] nums) {
        //判空
        if (0 == nums.length) {
            return 0;
        }
        //使用快慢指针循环遍历，快指针每次移动一位，计算当前子数组长度sum，
        //如果sum >= s，比较并记录当前子数组长度，取最小长度，sum减去慢指针指向的元素，再移动一位，直到sum < s
        int fastpoint = 0,slowpoint = 0;
        int sum = 0,minLength = Integer.MAX_VALUE;
        while (fastpoint < nums.length) {
            sum += nums[fastpoint];
            while (sum >= s) {
                minLength = minLength > fastpoint - slowpoint + 1 ? fastpoint - slowpoint + 1 : minLength;
                sum -= nums[slowpoint];
                slowpoint++;
            }
            fastpoint++;
        }
        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    public static void main(String[] args) {
        Solution16 solution16 = new Solution16();
        System.err.println(solution16.minSubArrayLen(7,new int[]{2,3,1,2,4,3}));
    }

}
