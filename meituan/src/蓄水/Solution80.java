package 蓄水;

import java.util.ArrayList;
import java.util.List;

/**
 * 给定 N 个无限容量且初始均空的水缸，每个水缸配有一个水桶用来打水，第 i 个水缸配备的水桶容量记作 bucket[i]。小扣有以下两种操作：
 *
 * 升级水桶：选择任意一个水桶，使其容量增加为 bucket[i]+1
 * 蓄水：将全部水桶接满水，倒入各自对应的水缸
 * 每个水缸对应最低蓄水量记作 vat[i]，返回小扣至少需要多少次操作可以完成所有水缸蓄水要求。
 *
 * 注意：实际蓄水量 达到或超过 最低蓄水量，即完成蓄水要求
 *
 * 示例1：
 * 输入：bucket = [1,3], vat = [6,8]
 *
 * 输出：4
 *
 * 解释：
 * 第 1 次操作升级 bucket[1]；
 * 第 2 ~ 4 次操作均选择蓄水，即可完成蓄水要求。
 *
 * 示例2：
 * 输入：bucket = [9,0,1], vat = [0,2,2]
 *
 * 输出：3
 *
 * 解释：
 * 第 1 次操作均选择升级 bucket[1]
 * 第 2~3 次操作选择蓄水，即可完成蓄水要求。
 *
 * Created by Garden on 4/10/21 3:19 PM
 */
public class Solution80 {

    public int storeWater(int[] bucket, int[] vat) {
        int vatCount = vat.length;
        // 遍历水缸 找出需要升级的水桶索引
        List<Integer> needUpIndexs = new ArrayList<>();
        int maxNumber = Integer.MIN_VALUE;
        int maxNumberIndex = -1;
        for (int i = 0; i < vatCount; i++) {
            if (vat[i] == 0) {
                continue;
            }
            if (bucket[i] == 0) {
                needUpIndexs.add(i);
                continue;
            }
            int currNumber = vat[i] % bucket[i] == 0 ? vat[i] / bucket[i] : vat[i] / bucket[i] + 1;
            if (currNumber > maxNumber) {
                maxNumber = currNumber;
                maxNumberIndex = i;
            }
        }
        if (needUpIndexs.isEmpty()) {
            needUpIndexs.add(maxNumberIndex);
        }
        // 遍历水缸 找出目标倒入次数
        int minNumber = Integer.MAX_VALUE;
        for (int i = 0; i < vatCount; i++) {
            if (vat[i] != 0 && bucket[i] != 0) {
                int currNumber = vat[i] % bucket[i] == 0 ? vat[i] / bucket[i] : vat[i] / bucket[i] + 1;
                if (currNumber < minNumber) {
                    minNumber = currNumber;
                }
            }
        }
        // 升级水桶
        int upCount = 0;
        for (int i = 0; i < needUpIndexs.size(); i++) {
            int currNumber = 0;
            while (currNumber != minNumber){
                bucket[needUpIndexs.get(i)] = bucket[needUpIndexs.get(i)] + 1;
                upCount++;
                currNumber = vat[i] % bucket[needUpIndexs.get(i)] == 0 ? vat[i] / bucket[needUpIndexs.get(i)] : vat[i] / bucket[needUpIndexs.get(i)] + 1;
            }
        }

        return upCount + minNumber;
    }

}
