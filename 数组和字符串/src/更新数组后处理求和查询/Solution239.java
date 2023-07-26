package 更新数组后处理求和查询;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.stream.IntStream;

/**
 * 给你两个下标从 0 开始的数组 nums1 和 nums2 ，和一个二维数组 queries 表示一些操作。总共有 3 种类型的操作：
 * <p>
 * 操作类型 1 为 queries[i] = [1, l, r] 。你需要将 nums1 从下标 l 到下标 r 的所有 0 反转成 1 或将 1 反转成 0 。l 和 r 下标都从 0 开始。
 * 操作类型 2 为 queries[i] = [2, p, 0] 。对于 0 <= i < n 中的所有下标，令 nums2[i] = nums2[i] + nums1[i] * p 。
 * 操作类型 3 为 queries[i] = [3, 0, 0] 。求 nums2 中所有元素的和。
 * 请你返回一个数组，包含所有第三种操作类型的答案。
 * <p>
 * 示例1：
 * 输入：nums1 = [1,0,1], nums2 = [0,0,0], queries = [[1,1,1],[2,1,0],[3,0,0]]
 * 输出：[3]
 * 解释：第一个操作后 nums1 变为 [1,1,1] 。第二个操作后，nums2 变成 [1,1,1] ，所以第三个操作的答案为 3 。所以返回 [3] 。
 * <p>
 * 示例2：
 * 输入：nums1 = [1], nums2 = [5], queries = [[2,0,0],[3,0,0]]
 * 输出：[5]
 * 解释：第一个操作后，nums2 保持不变为 [5] ，所以第二个操作的答案是 5 。所以返回 [5] 。
 * <p>
 * 提示：
 * 1 <= nums1.length,nums2.length <= 105
 * nums1.length = nums2.length
 * 1 <= queries.length <= 105
 * queries[i].length = 3
 * 0 <= l <= r <= nums1.length - 1
 * 0 <= p <= 106
 * 0 <= nums1[i] <= 1
 * 0 <= nums2[i] <= 109
 */
public class Solution239 {

    public long[] handleQuery(int[] nums1, int[] nums2, int[][] queries) {
        List<Long> ans = new ArrayList<>();
        BitSet set = new BitSet(nums1.length);
        for (int i = 0; i < nums1.length; i++) {
            if (nums1[i] == 1) {
                set.set(i);
            }
        }
        long sum = IntStream.of(nums2).mapToLong(Long::valueOf).sum();

        for (int i = 0; i < queries.length; i++) {
            int[] querie = queries[i];
            int type = querie[0];

            if (type == 1) {
                set.flip(querie[1], querie[2] + 1);
            } else if (type == 2) {
                sum += (long) set.cardinality() * querie[1];
            } else {
                ans.add(sum);
            }

        }

        return ans.stream().mapToLong(Long::longValue).toArray();
    }

    public static void main(String[] args) {
        Solution239 solution239 = new Solution239();
        System.out.println(solution239.handleQuery(new int[]{1, 0, 1}, new int[]{0, 0, 0}, new int[][]{{1, 1, 1}, {2, 1, 0}, {3, 0, 0}})[0]);
        BitSet set = new BitSet(4);
        set.set(0);
        set.set(1);
        set.set(2);
        set.set(3);
        System.out.println(set.cardinality());
    }

}
