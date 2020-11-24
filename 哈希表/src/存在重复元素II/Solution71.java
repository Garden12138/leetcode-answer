package 存在重复元素II;

import java.util.HashMap;
import java.util.Map;

/**
 * 给定一个整数数组和一个整数 k，判断数组中是否存在两个不同的索引 i 和 j，使得 nums [i] = nums [j]，并且 i 和 j 的差的 绝对值 至多为 k。
 *
 * 示例1：
 * 输入: nums = [1,2,3,1], k = 3
 * 输出: true
 *
 * 示例2：
 * 输入: nums = [1,0,1,1], k = 1
 * 输出: true
 *
 * 输入: nums = [1,2,3,1,2,3], k = 2
 * 输出: false
 *
 * Created by Garden on 2020-11-24 09:46
 */
public class Solution71 {

    public boolean containsNearbyDuplicate(int[] nums, int k) {
        //使用哈希映射辅助实现
        Map<Integer,Integer> map = new HashMap<>();
        //遍历数组
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                int value =  map.get(nums[i]);
                if ((i - value) <= k) {
                    return true;
                }else {
                    map.put(nums[i],i);
                }
            }else {
                map.put(nums[i],i);
            }
        }
        return false;
    }

}
