package 四数相加II;

import java.util.HashMap;
import java.util.Map;

/**
 * 给定四个包含整数的数组列表 A , B , C , D ,计算有多少个元组 (i, j, k, l) ，使得 A[i] + B[j] + C[k] + D[l] = 0。
 * 为了使问题简单化，所有的 A, B, C, D 具有相同的长度 N，且 0 ≤ N ≤ 500 。所有整数的范围在 -228 到 228 - 1 之间，最终结果不会超过 231 - 1 。
 * 例如:
 *
 * 输入:
 * A = [ 1, 2]
 * B = [-2,-1]
 * C = [-1, 2]
 * D = [ 0, 2]
 *
 * 输出:
 * 2
 *
 * 解释:
 * 两个元组如下:
 * 1. (0, 0, 0, 1) -> A[0] + B[0] + C[0] + D[1] = 1 + (-2) + (-1) + 2 = 0
 * 2. (1, 1, 0, 0) -> A[1] + B[1] + C[0] + D[0] = 2 + (-1) + (-1) + 0 = 0
 *
 * Created by Garden on 2020-12-02 15:43
 */
public class Solution77 {

    public int fourSumCount(int[] A, int[] B, int[] C, int[] D) {
        //使用哈希映射辅助实现，key为AB数组配对之和，value为配对之和次数
        Map<Integer,Integer> abSumMap = new HashMap<>();
        //AB数组配对
        for (int a : A) {
            for (int b : B) {
                abSumMap.put(a + b, abSumMap.getOrDefault(a + b, 0) + 1);
            }
        }
        //声明返回值
        int fourSumCount = 0;
        //CD数组配对，取配对之和相反数，若存在abSumMap中，则符合总和为0，累计返回值
        for (int c : C) {
            for (int d : D) {
                if (abSumMap.containsKey(-(c + d))) {
                    fourSumCount += abSumMap.get(-(c + d));
                }
            }
        }
        //返回
        return fourSumCount;
    }

}
