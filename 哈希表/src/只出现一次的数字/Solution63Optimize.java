package 只出现一次的数字;

import java.util.Arrays;

/**
 * 优化版本
 * Created by Garden on 2020-11-12 16:40
 */
public class Solution63Optimize {

    public int singleNumber(int[] nums) {
        //使用异或辅助实现，整数二进制每位匹对，两两相同为0，否则为1
        //两个整数进行异或运算，结果再对上一次异或的其中一个整数进行异或运算，最终结果为上一次异或的另一个整数，如4 ^ 1 = 5 => 5 ^ 1 = 4
        int num = nums[0];
        for (int i = 1; i < nums.length; i++) {
            System.err.println("before ^ " + num);
            num = num ^ nums[i];
            System.err.println("after ^ " + num);
        }
        return num;
    }

    public static void main(String[] args) {
        Solution63Optimize solution63Optimize = new Solution63Optimize();
        int[] arr = new int[]{4,1,2,1,2};
        solution63Optimize.singleNumber(arr);
    }

}
