package 最大连续1的个数;

/**
 * 给定一个二进制数组， 计算其中最大连续1的个数。
 * 示例：
 * 输入: [1,1,0,1,1,1]
 * 输出: 3
 * 解释: 开头的两位和最后的三位都是连续1，所以最大连续1的个数是 3.
 * Created by Garden on 2020-08-18 19:48
 */
public class Solution15 {

    public int findMaxConsecutiveOnes(int[] nums) {
        //使用快慢指针循环遍历，快指针遍历数组，每次移动一位，快指针遇到1时慢指针移动一位，快指针遇到0（或者最后一位是1）时，记录慢指针位置（连续1个数），如果大于当前最大连续1个数则重置赋值
        int total = 0;
        for (int fastpoint = 0, slowpoint = 0; fastpoint < nums.length; fastpoint++) {
            //快指针最后一位为1时，先移动慢指针，再比较并记录连续1个数，最后重置慢指针
            if (fastpoint == nums.length - 1 && nums[fastpoint] == 1) {
                slowpoint++;
                total = slowpoint > total ? slowpoint : total;
                slowpoint = 0;
            }
            //快指针为1时（最后一位除外），移动慢指针
            else if (nums[fastpoint] == 1) {
                slowpoint++;
            }else {
                //快指针为0时，比较并记录连续1个数，重置慢指针
                total = slowpoint > total ? slowpoint : total;
                slowpoint = 0;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Solution15 solution15 = new Solution15();
        System.err.println(solution15.findMaxConsecutiveOnes(new int[]{1,1,0,1,1,1}));
    }

}
