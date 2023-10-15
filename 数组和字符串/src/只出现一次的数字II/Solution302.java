package 只出现一次的数字II;

/**
 *
 * 给你一个整数数组 nums ，除某个元素仅出现 一次 外，其余每个元素都恰出现 三次 。请你找出并返回那个只出现了一次的元素。
 *
 * 你必须设计并实现线性时间复杂度的算法且使用常数级空间来解决此问题。
 *
 * 示例1：
 * 输入：nums = [2,2,3,2]
 * 输出：3
 *
 * 示例2：
 * 输入：nums = [0,1,0,1,0,1,99]
 * 输出：99
 *
 * 提示：
 * 1 <= nums.length <= 3 * 104
 * -231 <= nums[i] <= 231 - 1
 * nums 中，除某个元素仅出现 一次 外，其余每个元素都恰出现 三次
 *
 * @author Garden
 * @date: 2023/10/15 15:47
 */
public class Solution302 {

    public int singleNumber(int[] nums) {
        int res = 0;
        // 整型为32位，从最低位开始遍历每个元素的位数
        for(int i = 0; i < 32; i++){
            // count用于统计每个元素当前位数出现1的次数
            int count = 0;
            for (int j = 0; j < nums.length; j++) {
                // 当前元素右移当前位数且与1进行&运算，若相同则返回1，否则返回0，若结果为1则表示当前元素当前位数出现1，则count++
                if ((nums[j] >> i & 1) == 1) {
                    count++;
                }
            }
            // 若 count % 3 != 0 则表示当前位数代表的1为答案元素的其中一位数的值1
            if (count % 3 != 0) {
                // 取出当前位数代表的1并与答案进行|运算，计算最终的答案值
                res = res | 1 << i;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(3 >> 0 & 1);
        System.out.println(0 | 1 << 0);
    }

}
