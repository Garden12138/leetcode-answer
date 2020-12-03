package 前K个高频元素;

import java.util.*;

/**
 * 给定一个非空的整数数组，返回其中出现频率前 k 高的元素。
 *
 * 示例1：
 * 输入: nums = [1,1,1,2,2,3], k = 2
 * 输出: [1,2]
 *
 * 示例2：
 * 输入: nums = [1], k = 1
 * 输出: [1]
 *
 * Created by Garden on 2020-12-03 14:22
 */
public class Solution78 {

    public int[] topKFrequent(int[] nums, int k) {
        //使用哈希映射辅助实现，以整数数组为key，出现次数为value
        Map<Integer,Integer> map = new HashMap<>();
        //遍历整数数组，维护哈希映射
        for (int num : nums) {
            map.put(num,map.getOrDefault(num,0) + 1);
        }
        //使用优先队列辅助实现
        PriorityQueue<Map.Entry<Integer, Integer>> queue = new PriorityQueue<>((e1, e2) -> e2.getValue() - e1.getValue());
        queue.addAll(map.entrySet());
        int[] arr = new int[k];
        for (int i = 0; i < k && !queue.isEmpty(); ++i){
            arr[i] = queue.poll().getKey();
        }
        return arr;
    }

}
