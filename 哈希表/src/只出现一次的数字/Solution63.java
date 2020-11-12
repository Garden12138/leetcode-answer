package 只出现一次的数字;

import java.util.HashSet;
import java.util.Set;

/**
 * 给定一个非空整数数组，除了某个元素只出现一次以外，其余每个元素均出现两次。找出那个只出现了一次的元素。
 * 说明：
 * 你的算法应该具有线性时间复杂度。 你可以不使用额外空间来实现吗？
 *
 * 示例1：
 * 输入: [2,2,1]
 * 输出: 1
 *
 * 示例2：
 * 输入: [4,1,2,1,2]
 * 输出: 4
 *
 * Created by Garden on 2020-11-12 16:23
 */
public class Solution63 {

    public int singleNumber(int[] nums) {
        //使用哈希集合辅助实现
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (set.contains(nums[i])) {
                set.remove(nums[i]);
                continue;
            }
            set.add(nums[i]);
        }
        return set.isEmpty() ? -1 : set.iterator().next();
    }

}
