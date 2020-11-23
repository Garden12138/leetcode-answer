package 两个数组的交集II;

import java.util.*;

/**
 * 给定两个数组，编写一个函数来计算它们的交集。
 *
 * 示例1：
 * 输入：nums1 = [1,2,2,1], nums2 = [2,2]
 * 输出：[2,2]
 *
 * 示例2：
 * 输入：nums1 = [4,9,5], nums2 = [9,4,9,8,4]
 * 输出：[4,9]
 *
 * 说明：
 * 输出结果中每个元素出现的次数，应与元素在两个数组中出现次数的最小值一致。
 * 我们可以不考虑输出结果的顺序。
 *
 * Created by Garden on 2020-11-23 15:45
 */
public class Solution70 {

    public int[] intersect(int[] nums1, int[] nums2) {
        //取长度较小的数组进行哈希映射维护
        if (nums1.length > nums2.length) {
            return intersect(nums2,nums1);
        }
        //使用哈希映射辅助实现，维护较小数组数值及其出现次数
        Map<Integer,Integer> map = new HashMap<>();
        for (int num : nums1) {
            int sum = map.getOrDefault(num,0) + 1;
            map.put(num,sum);
        }
        //遍历较大数组，若存在哈希映射中且出现次数大于0，则加入交集数组中；否则，不作处理
        List<Integer> list = new ArrayList<>();
        for (int num : nums2) {
            int sum = map.getOrDefault(num,0);
            if (sum > 0) {
                list.add(num);
                map.put(num,--sum);
            }
        }
        //返回交集数组
        int[] arr = new int[list.size()];
        int i = 0;
        for (Integer num : list) {
            arr[i] = num;
            i++;
        }
        return arr;
    }

}
