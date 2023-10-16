package 只出现一次的数字III;

/**
 *
 * 给你一个整数数组 nums，其中恰好有两个元素只出现一次，其余所有元素均出现两次。 找出只出现一次的那两个元素。你可以按 任意顺序 返回答案。
 *
 * 你必须设计并实现线性时间复杂度的算法且仅使用常量额外空间来解决此问题。
 *
 * 示例1：
 * 输入：nums = [1,2,1,3,2,5]
 * 输出：[3,5]
 * 解释：[5, 3] 也是有效的答案。
 *
 * 示例2：
 * 输入：nums = [-1,0]
 * 输出：[-1,0]
 *
 * 示例3：
 * 输入：nums = [0,1]
 * 输出：[1,0]
 *
 * 提示：
 * 2 <= nums.length <= 3 * 104
 * -231 <= nums[i] <= 231 - 1
 * 除两个只出现一次的整数外，nums 中的其他数字都出现两次
 *
 * @author Garden
 * @date: 2023/10/16 16:55
 */
public class Solution303 {

    public int[] singleNumber(int[] nums) {
        // 对所有数字进行按位异或运算，结果为答案中的两个数字的异或运算结果
        int xornum = 0;
        for (int num : nums) {
            xornum ^= num;
        }
        // 取答案中的两个数字的异或运算结果中的某一位的值为1，且与所有数字进行&运算，运算结果分为非0和0，答案中的两个数组分别在非0和0的分组中，故对非0和0的分组进行异或运算，最终结果为答案
        // 正数与其绝对值相同的负数的&运算结果为有且只有一位值为1的二进制表示形式
        int lsb = xornum == Integer.MIN_VALUE ? xornum : xornum & -xornum;
        int t1 = 0, t2 = 0;
        for (int num : nums) {
            if ((lsb & num) != 0) {
                t1 ^= num;
            } else {
                t2 ^= num;
            }
        }
        return new int[]{t1, t2};
    }

    public static void main(String[] args) {
        int xornum = 100;
        System.out.println(xornum & -xornum);
    }

}
