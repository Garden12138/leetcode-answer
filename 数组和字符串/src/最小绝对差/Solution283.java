package 最小绝对差;

import java.util.*;

/**
 * 给你个整数数组 arr，其中每个元素都 不相同。
 *
 * 请你找到所有具有最小绝对差的元素对，并且按升序的顺序返回。
 *
 * 每对元素对 [a,b] 如下：
 *
 * a , b 均为数组 arr 中的元素
 * a < b
 * b - a 等于 arr 中任意两个元素的最小绝对差
 *
 * 示例1：
 * 输入：arr = [4,2,1,3]
 * 输出：[[1,2],[2,3],[3,4]]
 *
 * 示例2：
 * 输入：arr = [1,3,6,10,15]
 * 输出：[[1,3]]
 *
 * 示例3：
 * 输入：arr = [3,8,-10,23,19,-4,-14,27]
 * 输出：[[-14,-10],[19,23],[23,27]]
 *
 * 提示：
 * 2 <= arr.length <= 10^5
 * -10^6 <= arr[i] <= 10^6
 *
 * @author Garden
 * @date: 2023/9/8 09:53
 */
public class Solution283 {

    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);
        int min = Integer.MAX_VALUE, n = arr.length;
        Map<Integer, List<List<Integer>>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            if (i + 1 == n) {
                break;
            }
            int curr = Math.abs(arr[i] - arr[i + 1]);
            if (curr <= min) {
                min = curr;
                List<Integer> list = new ArrayList<>();
                list.add(arr[i]);
                list.add(arr[i + 1]);
                List<List<Integer>> value = map.get(min);
                if (null == value) {
                    value = new ArrayList<>();
                }
                value.add(list);
                map.put(min, value);
            }
        }
        return map.get(min);
    }

}
