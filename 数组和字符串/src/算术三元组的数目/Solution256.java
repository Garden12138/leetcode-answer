package 算术三元组的数目;

/**
 *
 * 给你一个下标从 0 开始、严格递增 的整数数组 nums 和一个正整数 diff 。如果满足下述全部条件，则三元组 (i, j, k) 就是一个 算术三元组 ：
 *
 * i < j < k ，
 * nums[j] - nums[i] == diff 且
 * nums[k] - nums[j] == diff
 * 返回不同 算术三元组 的数目。
 *
 * 示例1：
 * 输入：nums = [0,1,4,6,7,10], diff = 3
 * 输出：2
 * 解释：
 * (1, 2, 4) 是算术三元组：7 - 4 == 3 且 4 - 1 == 3 。
 * (2, 4, 5) 是算术三元组：10 - 7 == 3 且 7 - 4 == 3 。
 *
 * 示例2：
 * 输入：nums = [4,5,6,7,8,9], diff = 2
 * 输出：2
 * 解释：
 * (0, 2, 4) 是算术三元组：8 - 6 == 2 且 6 - 4 == 2 。
 * (1, 3, 5) 是算术三元组：9 - 7 == 2 且 7 - 5 == 2 。
 *
 * 提示：
 * 3 <= nums.length <= 200
 * 0 <= nums[i] <= 200
 * 1 <= diff <= 50
 * nums 严格 递增
 *
 * @author Garden
 * @date: 2023/8/12 14:36
 */
public class Solution256 {

    public int arithmeticTriplets(int[] nums, int diff) {
        int ans = 0, n = nums.length;
        for (int i = 0; i < n; i++) {
            int l = i + 1, r = n - 1;
            while (l < r) {
                int lv = nums[l] - nums[i];
                if (lv < diff) {
                    l++;
                    continue;
                } else if (lv > diff) {
                    break;
                } else {
                    while (l < r) {
                        int rv = nums[r] - nums[l];
                        if (rv > diff) {
                            r--;
                            continue;
                        } else if (rv < diff) {
                            break;
                        } else {
                            ans++;
                            break;
                        }
                    }
                    break;
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution256 s = new Solution256();
        System.out.println(s.arithmeticTriplets(new int[]{0,1,4,6,7,10}, 3));
    }

}
