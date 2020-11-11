package 存在重复元素;

import java.util.HashSet;
import java.util.Set;

/**
 * 给定一个整数数组，判断是否存在重复元素。
 * 如果任意一值在数组中出现至少两次，函数返回 true 。如果数组中每个元素都不相同，则返回 false 。
 *
 * 示例1：
 * 输入: [1,2,3,1]
 * 输出: true
 *
 * 示例2：
 * 输入: [1,2,3,4]
 * 输出: false
 *
 * 示例3：
 * 输入: [1,1,1,3,3,4,3,2,4,2]
 * 输出: true
 *
 * Created by Garden on 2020-11-11 21:56
 */
public class Solution62 {

    public boolean containsDuplicate(int[] nums) {
        //使用哈希集合辅助实现
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (set.contains(nums[i])) {
                return true;
            }
            set.add(nums[i]);
        }
        return false;
    }

}
